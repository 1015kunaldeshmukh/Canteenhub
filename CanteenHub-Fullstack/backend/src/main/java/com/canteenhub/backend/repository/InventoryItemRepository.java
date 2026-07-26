package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, String> {
    List<InventoryItem> findByVendorIdOrderByItemNameAsc(String vendorId);
    List<InventoryItem> findAllByOrderByVendorIdAscItemNameAsc();
}
