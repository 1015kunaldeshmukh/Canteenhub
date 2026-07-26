package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.EmployeeRequest;
import com.canteenhub.backend.entity.Employee;
import com.canteenhub.backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee add(EmployeeRequest req, String addedBy) {
        String id = "EMP-" + Long.toString(System.currentTimeMillis(), 36).toUpperCase();
        Employee employee = Employee.builder()
                .id(id)
                .name(req.getName())
                .email(req.getEmail())
                .phone(req.getPhone())
                .designation(req.getDesignation())
                .vendorId(req.getVendorId())
                .vendorName(req.getVendorName())
                .joinedAt(Instant.now())
                .addedBy(addedBy)
                .build();
        return employeeRepository.save(employee);
    }

    @Transactional(readOnly = true)
    public List<Employee> getByVendor(String vendorId) {
        return employeeRepository.findByVendorId(vendorId);
    }

    @Transactional(readOnly = true)
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public void remove(String id) {
        employeeRepository.deleteById(id);
    }
}
