package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.MenuItemRequest;
import com.canteenhub.backend.entity.MenuItem;
import com.canteenhub.backend.entity.Vendor;
import com.canteenhub.backend.service.VendorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VendorController {

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @GetMapping("/vendors")
    public ResponseEntity<List<Vendor>> getAllVendors() {
        return ResponseEntity.ok(vendorService.getAllVendors());
    }

    @GetMapping("/vendors/{id}")
    public ResponseEntity<Vendor> getVendor(@PathVariable String id) {
        return ResponseEntity.ok(vendorService.getVendor(id));
    }

    @GetMapping("/vendors/{id}/items")
    public ResponseEntity<List<MenuItem>> getVendorItems(@PathVariable String id) {
        return ResponseEntity.ok(vendorService.getVendorItems(id));
    }

    @GetMapping("/items")
    public ResponseEntity<List<MenuItem>> getAllItems() {
        return ResponseEntity.ok(vendorService.getAllItems());
    }

    @GetMapping("/cuisines")
    public ResponseEntity<List<String>> getAllCuisines() {
        return ResponseEntity.ok(vendorService.getAllCuisines());
    }

    @PostMapping("/vendors/{vendorId}/items")
    public ResponseEntity<MenuItem> createItem(@PathVariable String vendorId, @RequestBody MenuItemRequest req) {
        return ResponseEntity.ok(vendorService.createItem(vendorId, req));
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<MenuItem> updateItem(@PathVariable String id, @RequestBody MenuItemRequest req) {
        return ResponseEntity.ok(vendorService.updateItem(id, req));
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable String id) {
        vendorService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
