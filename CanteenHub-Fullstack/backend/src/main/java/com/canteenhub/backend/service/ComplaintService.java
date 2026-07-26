package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.ComplaintRequest;
import com.canteenhub.backend.entity.Complaint;
import com.canteenhub.backend.entity.ComplaintStatus;
import com.canteenhub.backend.exception.BadRequestException;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.ComplaintRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    public Complaint raise(ComplaintRequest req) {
        String id = "CMP-" + Long.toString(System.currentTimeMillis(), 36).toUpperCase();
        Complaint complaint = Complaint.builder()
                .id(id)
                .name(req.getName())
                .email(req.getEmail())
                .category(req.getCategory())
                .orderId(req.getOrderId())
                .description(req.getDescription())
                .status(ComplaintStatus.OPEN)
                .createdAt(Instant.now())
                .build();
        return complaintRepository.save(complaint);
    }

    @Transactional(readOnly = true)
    public Complaint get(String id) {
        return complaintRepository.findById(id.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Complaint> getAll() {
        return complaintRepository.findAllByOrderByCreatedAtDesc();
    }

    public Complaint updateStatus(String id, String statusStr) {
        Complaint complaint = get(id);
        ComplaintStatus status;
        try {
            status = ComplaintStatus.valueOf(statusStr.trim().toUpperCase());
        } catch (Exception e) {
            throw new BadRequestException("Invalid status: " + statusStr);
        }
        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }
}
