package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.InventoryItemRequest;
import com.canteenhub.backend.dto.StockAdjustRequest;
import com.canteenhub.backend.entity.InventoryItem;
import com.canteenhub.backend.exception.BadRequestException;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class InventoryService {

    private final InventoryItemRepository inventoryItemRepository;

    public InventoryService(InventoryItemRepository inventoryItemRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
    }

    @Transactional(readOnly = true)
    public List<InventoryItem> getForVendor(String vendorId) {
        return inventoryItemRepository.findByVendorIdOrderByItemNameAsc(vendorId);
    }

    @Transactional(readOnly = true)
    public List<InventoryItem> getAll() {
        return inventoryItemRepository.findAllByOrderByVendorIdAscItemNameAsc();
    }

    @Transactional(readOnly = true)
    public List<InventoryItem> getLowStock(String vendorId) {
        List<InventoryItem> items = (vendorId == null || vendorId.isBlank())
                ? getAll()
                : getForVendor(vendorId);
        return items.stream().filter(InventoryItem::isLowStock).collect(Collectors.toList());
    }

    public InventoryItem create(InventoryItemRequest req) {
        if (req.getVendorId() == null || req.getItemName() == null) {
            throw new BadRequestException("vendorId and itemName are required");
        }
        InventoryItem item = InventoryItem.builder()
                .id("inv-" + UUID.randomUUID().toString().substring(0, 8))
                .vendorId(req.getVendorId())
                .vendorName(req.getVendorName())
                .itemName(req.getItemName())
                .unit(req.getUnit() == null ? "units" : req.getUnit())
                .quantityAvailable(req.getQuantityAvailable() == null ? 0 : req.getQuantityAvailable())
                .reorderLevel(req.getReorderLevel() == null ? 0 : req.getReorderLevel())
                .linkedMenuItemId(req.getLinkedMenuItemId())
                .lastRestockedAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
        return inventoryItemRepository.save(item);
    }

    public InventoryItem update(String id, InventoryItemRequest req) {
        InventoryItem item = getById(id);
        if (req.getItemName() != null) item.setItemName(req.getItemName());
        if (req.getUnit() != null) item.setUnit(req.getUnit());
        if (req.getQuantityAvailable() != null) item.setQuantityAvailable(req.getQuantityAvailable());
        if (req.getReorderLevel() != null) item.setReorderLevel(req.getReorderLevel());
        if (req.getLinkedMenuItemId() != null) item.setLinkedMenuItemId(req.getLinkedMenuItemId());
        if (req.getVendorName() != null) item.setVendorName(req.getVendorName());
        item.setUpdatedAt(Instant.now());
        return inventoryItemRepository.save(item);
    }

    public InventoryItem adjustStock(String id, StockAdjustRequest req) {
        if (req.getDelta() == null) {
            throw new BadRequestException("delta is required");
        }
        InventoryItem item = getById(id);
        double updated = (item.getQuantityAvailable() == null ? 0 : item.getQuantityAvailable()) + req.getDelta();
        if (updated < 0) {
            throw new BadRequestException("Insufficient stock for " + item.getItemName());
        }
        item.setQuantityAvailable(updated);
        if (req.getDelta() > 0) {
            item.setLastRestockedAt(Instant.now());
        }
        item.setUpdatedAt(Instant.now());
        return inventoryItemRepository.save(item);
    }

    public void delete(String id) {
        if (!inventoryItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Inventory item not found: " + id);
        }
        inventoryItemRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public InventoryItem getById(String id) {
        return inventoryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found: " + id));
    }
}
