package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.EmployeeRequest;
import com.canteenhub.backend.entity.Employee;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<Employee> add(@AuthenticationPrincipal AuthPrincipal principal,
                                         @Valid @RequestBody EmployeeRequest req) {
        return ResponseEntity.ok(employeeService.add(req, principal.getEmail()));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getByVendor(@RequestParam(required = false) String vendorId) {
        if (vendorId != null && !vendorId.isBlank()) {
            return ResponseEntity.ok(employeeService.getByVendor(vendorId));
        }
        return ResponseEntity.ok(employeeService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable String id) {
        employeeService.remove(id);
        return ResponseEntity.noContent().build();
    }
}
