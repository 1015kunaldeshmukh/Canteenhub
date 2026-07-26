package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.CreatePaymentOrderRequest;
import com.canteenhub.backend.dto.PaymentOrderResponse;
import com.canteenhub.backend.dto.VerifyPaymentRequest;
import com.canteenhub.backend.entity.Payment;
import com.canteenhub.backend.entity.PaymentStatus;
import com.canteenhub.backend.exception.BadRequestException;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import jakarta.annotation.PostConstruct;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.util.List;

/**
 * Real Razorpay integration (Orders API + payment signature verification).
 * Configure your Key Id / Key Secret in application.properties
 * (app.payment.razorpay.key-id / app.payment.razorpay.key-secret) or via the
 * RAZORPAY_KEY_ID / RAZORPAY_KEY_SECRET environment variables.
 *
 * Flow:
 *  1. Frontend calls POST /api/payments/create-order -> we create a Razorpay Order
 *     via the Orders API and return its id + your publishable key id.
 *  2. Frontend opens Razorpay Checkout with that order id, user pays.
 *  3. Checkout's success handler gives us razorpay_order_id, razorpay_payment_id
 *     and razorpay_signature, which we send to POST /api/payments/verify.
 *  4. We verify the signature with Razorpay's Utils.verifyPaymentSignature and
 *     mark the payment SUCCESS/FAILED accordingly.
 */
@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;

    @Value("${app.payment.razorpay.key-id}")
    private String keyId;

    @Value("${app.payment.razorpay.key-secret}")
    private String keySecret;

    private RazorpayClient razorpayClient;

    /** e.g. pay-20260726-143205-118 (date-time based, not random) */
    private static final DateTimeFormatter PAYMENT_ID_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS").withZone(ZoneId.systemDefault());

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @PostConstruct
    private void init() {
        try {
            this.razorpayClient = new RazorpayClient(keyId, keySecret);
        } catch (RazorpayException e) {
            // Keys not configured yet (e.g. still the placeholder defaults). We don't want
            // app startup to fail just because payments aren't set up yet - the error will
            // surface clearly the first time someone actually tries to create an order.
            this.razorpayClient = null;
        }
    }

    public PaymentOrderResponse createOrder(Long userId, CreatePaymentOrderRequest req) {
        if (req.getAmount() == null || req.getAmount() <= 0) {
            throw new BadRequestException("A valid amount is required to create a payment order");
        }
        if (razorpayClient == null) {
            throw new BadRequestException(
                    "Razorpay is not configured. Set app.payment.razorpay.key-id / key-secret " +
                    "(or RAZORPAY_KEY_ID / RAZORPAY_KEY_SECRET) with your Razorpay test keys.");
        }

        String paymentId = "pay-" + PAYMENT_ID_FORMAT.format(Instant.now());
        // Razorpay expects the amount in the smallest currency unit (paise for INR).
        long amountInPaise = Math.round(req.getAmount() * 100);

        String gatewayOrderId;
        try {
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amountInPaise);
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", paymentId);
            orderRequest.put("payment_capture", 1);
            Order rzpOrder = razorpayClient.orders.create(orderRequest);
            gatewayOrderId = rzpOrder.get("id");
        } catch (RazorpayException e) {
            throw new BadRequestException("Unable to create Razorpay order: " + e.getMessage());
        }

        Payment payment = Payment.builder()
                .id(paymentId)
                .orderId(req.getOrderId())
                .userId(userId)
                .amount(req.getAmount())
                .currency("INR")
                .method(req.getMethod() == null ? "UPI" : req.getMethod())
                .gatewayOrderId(gatewayOrderId)
                .status(PaymentStatus.CREATED)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
        Payment saved = paymentRepository.save(payment);

        return new PaymentOrderResponse(saved.getId(), gatewayOrderId, saved.getAmount(), saved.getCurrency(),
                keyId, saved.getStatus().name());
    }

    public Payment verifyPayment(Long userId, VerifyPaymentRequest req) {
        if (req.getGatewayOrderId() == null || req.getGatewayPaymentId() == null || req.getSignature() == null) {
            throw new BadRequestException("gatewayOrderId, gatewayPaymentId and signature are required");
        }
        Payment payment = paymentRepository.findByGatewayOrderId(req.getGatewayOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Payment order not found"));

        if (!payment.getUserId().equals(userId)) {
            throw new BadRequestException("This payment does not belong to the current user");
        }

        boolean signatureOk;
        try {
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", req.getGatewayOrderId());
            options.put("razorpay_payment_id", req.getGatewayPaymentId());
            options.put("razorpay_signature", req.getSignature());
            signatureOk = Utils.verifyPaymentSignature(options, keySecret);
        } catch (RazorpayException e) {
            signatureOk = false;
        }

        payment.setGatewayPaymentId(req.getGatewayPaymentId());
        payment.setUpdatedAt(Instant.now());
        if (req.getOrderId() != null) {
            payment.setOrderId(req.getOrderId());
        }

        payment.setStatus(signatureOk ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        return paymentRepository.save(payment);
    }

    @Transactional(readOnly = true)
    public List<Payment> getForOrder(String orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    @Transactional(readOnly = true)
    public List<Payment> getForUser(Long userId) {
        return paymentRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
