package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.InventoryItemRequest;
import com.canteenhub.backend.dto.StockAdjustRequest;
import com.canteenhub.backend.entity.InventoryItem;
import com.canteenhub.backend.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<InventoryItem>> getForVendor(@PathVariable String vendorId) {
        return ResponseEntity.ok(inventoryService.getForVendor(vendorId));
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<InventoryItem>> getAll() {
        return ResponseEntity.ok(inventoryService.getAll());
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<InventoryItem>> getLowStock(@RequestParam(required = false) String vendorId) {
        return ResponseEntity.ok(inventoryService.getLowStock(vendorId));
    }

    @PostMapping
    public ResponseEntity<InventoryItem> create(@RequestBody InventoryItemRequest req) {
        return ResponseEntity.ok(inventoryService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> update(@PathVariable String id, @RequestBody InventoryItemRequest req) {
        return ResponseEntity.ok(inventoryService.update(id, req));
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<InventoryItem> adjustStock(@PathVariable String id, @RequestBody StockAdjustRequest req) {
        return ResponseEntity.ok(inventoryService.adjustStock(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        inventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
