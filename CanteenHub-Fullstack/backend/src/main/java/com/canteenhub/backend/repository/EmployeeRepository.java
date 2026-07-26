package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
    List<Employee> findByVendorId(String vendorId);
}
