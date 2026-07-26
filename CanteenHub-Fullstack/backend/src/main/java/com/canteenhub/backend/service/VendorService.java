package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.MenuItemRequest;
import com.canteenhub.backend.entity.MenuItem;
import com.canteenhub.backend.entity.Vendor;
import com.canteenhub.backend.exception.BadRequestException;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.MenuItemRepository;
import com.canteenhub.backend.repository.VendorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class VendorService {

    private final VendorRepository vendorRepository;
    private final MenuItemRepository menuItemRepository;

    public VendorService(VendorRepository vendorRepository, MenuItemRepository menuItemRepository) {
        this.vendorRepository = vendorRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    public Vendor getVendor(String id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found: " + id));
    }

    public List<MenuItem> getVendorItems(String vendorId) {
        return menuItemRepository.findByVendorId(vendorId);
    }

    public List<MenuItem> getAllItems() {
        return menuItemRepository.findAll();
    }

    public List<String> getAllCuisines() {
        return vendorRepository.findAll().stream()
                .flatMap(v -> v.getCuisines() == null ? List.<String>of().stream() : List.of(v.getCuisines().split(",")).stream())
                .map(String::trim)
                .distinct()
                .collect(Collectors.toList());
    }

    @Transactional
    public MenuItem createItem(String vendorId, MenuItemRequest req) {
        if (req.getName() == null || req.getName().isBlank() || req.getPrice() == null) {
            throw new BadRequestException("name and price are required");
        }
        Vendor vendor = getVendor(vendorId);
        MenuItem item = MenuItem.builder()
                .id("item-" + UUID.randomUUID().toString().substring(0, 8))
                .name(req.getName())
                .category(req.getCategory())
                .price(req.getPrice())
                .description(req.getDescription())
                .image(req.getImage())
                .veg(req.getVeg() == null || req.getVeg())
                .bestseller(req.getBestseller() != null && req.getBestseller())
                .rating(req.getRating())
                .vendor(vendor)
                .build();
        return menuItemRepository.save(item);
    }

    @Transactional
    public MenuItem updateItem(String itemId, MenuItemRequest req) {
        MenuItem item = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found: " + itemId));
        if (req.getName() != null) item.setName(req.getName());
        if (req.getCategory() != null) item.setCategory(req.getCategory());
        if (req.getPrice() != null) item.setPrice(req.getPrice());
        if (req.getDescription() != null) item.setDescription(req.getDescription());
        if (req.getImage() != null) item.setImage(req.getImage());
        if (req.getVeg() != null) item.setVeg(req.getVeg());
        if (req.getBestseller() != null) item.setBestseller(req.getBestseller());
        if (req.getRating() != null) item.setRating(req.getRating());
        return menuItemRepository.save(item);
    }

    @Transactional
    public void deleteItem(String itemId) {
        if (!menuItemRepository.existsById(itemId)) {
            throw new ResourceNotFoundException("Menu item not found: " + itemId);
        }
        menuItemRepository.deleteById(itemId);
    }
}
