package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, String> {
    List<CustomerOrder> findByUserIdOrderByPlacedAtDesc(Long userId);
    List<CustomerOrder> findByVendorIdOrderByPlacedAtDesc(String vendorId);
    List<CustomerOrder> findAllByOrderByPlacedAtDesc();
}
