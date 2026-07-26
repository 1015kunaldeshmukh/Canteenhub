package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, String> {
    List<MenuItem> findByVendorId(String vendorId);
}
