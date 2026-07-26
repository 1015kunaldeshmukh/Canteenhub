package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.ComplaintRequest;
import com.canteenhub.backend.dto.ComplaintStatusUpdateRequest;
import com.canteenhub.backend.entity.Complaint;
import com.canteenhub.backend.service.ComplaintService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping
    public ResponseEntity<Complaint> raise(@Valid @RequestBody ComplaintRequest req) {
        return ResponseEntity.ok(complaintService.raise(req));
    }

    @GetMapping("/track/{id}")
    public ResponseEntity<Complaint> track(@PathVariable String id) {
        return ResponseEntity.ok(complaintService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<Complaint>> getAll() {
        return ResponseEntity.ok(complaintService.getAll());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Complaint> updateStatus(@PathVariable String id,
                                                    @RequestBody ComplaintStatusUpdateRequest req) {
        return ResponseEntity.ok(complaintService.updateStatus(id, req.getStatus()));
    }
}
