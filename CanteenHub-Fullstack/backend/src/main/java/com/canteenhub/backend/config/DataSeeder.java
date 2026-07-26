package com.canteenhub.backend.config;

import com.canteenhub.backend.entity.*;
import com.canteenhub.backend.repository.StaffUserRepository;
import com.canteenhub.backend.repository.VendorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the database with the same demo vendors / menu / staff accounts that the
 * original frontend shipped with mock data, so the app works out of the box.
 * Only runs when the vendors table is empty (safe to restart the app repeatedly).
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final VendorRepository vendorRepository;
    private final StaffUserRepository staffUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final com.canteenhub.backend.repository.InventoryItemRepository inventoryItemRepository;

    public DataSeeder(VendorRepository vendorRepository, StaffUserRepository staffUserRepository,
                       PasswordEncoder passwordEncoder,
                       com.canteenhub.backend.repository.InventoryItemRepository inventoryItemRepository) {
        this.vendorRepository = vendorRepository;
        this.staffUserRepository = staffUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.inventoryItemRepository = inventoryItemRepository;
    }

    @Override
    public void run(String... args) {
        if (vendorRepository.count() == 0) {
            seedVendors();
        }
        if (staffUserRepository.count() == 0) {
            seedStaff();
        }
        if (inventoryItemRepository.count() == 0) {
            seedInventory();
        }
    }

    private void seedInventory() {
        for (Vendor v : vendorRepository.findAll()) {
            int i = 1;
            for (String ingredient : List.of("Rice/Flour (kg)", "Cooking Oil (litre)", "Fresh Vegetables (kg)", "Spice Mix (kg)")) {
                String[] parts = ingredient.split(" \\(");
                String name = parts[0];
                String unit = parts.length > 1 ? parts[1].replace(")", "") : "units";
                com.canteenhub.backend.entity.InventoryItem inv = com.canteenhub.backend.entity.InventoryItem.builder()
                        .id("inv-" + v.getId() + "-" + (i++))
                        .vendorId(v.getId())
                        .vendorName(v.getName())
                        .itemName(name)
                        .unit(unit)
                        .quantityAvailable(unit.equals("kg") ? 25.0 : 15.0)
                        .reorderLevel(unit.equals("kg") ? 5.0 : 4.0)
                        .lastRestockedAt(java.time.Instant.now())
                        .updatedAt(java.time.Instant.now())
                        .build();
                inventoryItemRepository.save(inv);
            }
        }
    }

    private void seedVendors() {
        vendorRepository.save(southCentral());
        vendorRepository.save(snackShack());
        vendorRepository.save(spiceJunction());
        vendorRepository.save(chaiPoint());
    }

    private Vendor southCentral() {
        Vendor v = Vendor.builder()
                .id("south-central").name("South Central")
                .tagline("Authentic South Indian tiffins & filter coffee")
                .cuisines("South Indian,Breakfast,Beverages")
                .rating(4.4).ratingCount(1240).deliveryTime(12).costForTwo(120)
                .location("Ground Floor, Block A")
                .banner("https://commons.wikimedia.org/wiki/Special:FilePath/Masala_dosa_01.jpg?width=800")
                .logo("\uD83E\uDD5E").offer("20% OFF up to \u20B940").isPromoted(true)
                .build();
        v.setItems(List.of(
                item("sc-1", "Idli Sambar", "Breakfast", 30, "2 soft idlis with fresh sambar and coconut chutney",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Idli_Sambar.JPG?width=400", true, true, 4.5, v),
                item("sc-2", "Masala Dosa", "Breakfast", 50, "Crispy dosa with spiced potato filling and chutneys",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Masala_dosa_01.jpg?width=400", true, true, 4.6, v),
                item("sc-3", "Poha", "Breakfast", 25, "Flattened rice with peanuts, onion, and curry leaves",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Kanda_poha.jpg?width=400", true, false, 4.1, v),
                item("sc-4", "Uttapam", "Breakfast", 45, "Thick savoury pancake topped with onion and tomato",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Uttapam.jpg?width=400", true, false, 4.2, v),
                item("sc-5", "Filter Coffee", "Beverages", 15, "Strong South Indian filter coffee with frothy milk",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Filter_Coffee.jpg?width=400", true, true, 4.7, v),
                item("sc-6", "Rava Kesari", "Breakfast", 20, "Sweet semolina pudding with ghee and cashews",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Sooji_Halwa_(Rava_Sheera).jpg?width=400", true, false, 4.0, v),
                item("sc-7", "Chicken Chettinad", "Main Course", 95, "Fiery Chettinad-style chicken curry with roasted spices",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Chicken_Chettinad.jpg?width=400", false, true, 4.6, v),
                item("sc-9", "Fish Fry", "Main Course", 90, "Pan-seared fish marinated in South Indian masala",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Fish_fry.jpg?width=400", false, false, 4.3, v)
        ));
        return v;
    }

    private Vendor snackShack() {
        Vendor v = Vendor.builder()
                .id("snack-shack").name("Snack Shack")
                .tagline("Quick bites & street-style snacks between classes")
                .cuisines("Street Food,Snacks,Fast Food")
                .rating(4.2).ratingCount(890).deliveryTime(8).costForTwo(100)
                .location("1st Floor, Block B")
                .banner("https://commons.wikimedia.org/wiki/Special:FilePath/Samosa.JPG?width=800")
                .logo("\uD83E\uDD5F").offer("Flat \u20B915 OFF above \u20B980").isPromoted(false)
                .build();
        v.setItems(List.of(
                item("ss-1", "Vada Pav", "Snacks", 20, "Mumbai's iconic spiced potato fritter in a soft bun",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Vada_Pav.jpg?width=400", true, true, 4.4, v),
                item("ss-2", "Samosa", "Snacks", 15, "Crispy pastry filled with spiced peas and potato",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Samosa.JPG?width=400", true, true, 4.3, v),
                item("ss-3", "Bread Pakora", "Snacks", 25, "Bread dipped in chickpea batter, deep fried golden",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Bread_pakora.jpg?width=400", true, false, 4.0, v),
                item("ss-4", "Pav Bhaji", "Main Course", 40, "Spiced mashed vegetable curry with buttered pav",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Pav_Bhaji.jpg?width=400", true, true, 4.5, v),
                item("ss-5", "Cheese Maggi", "Snacks", 35, "Loaded instant noodles with melted cheese",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Maggi_noodles.jpg?width=400", true, false, 4.3, v),
                item("ss-6", "French Fries", "Snacks", 45, "Crispy golden fries with peri-peri seasoning",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/French_Fries.JPG?width=400", true, false, 4.1, v),
                item("ss-7", "Chicken Roll", "Snacks", 55, "Spiced shredded chicken wrapped in a soft paratha",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Kathi_roll.jpg?width=400", false, true, 4.5, v),
                item("ss-8", "Egg Bhurji Pav", "Snacks", 40, "Spiced scrambled eggs served with buttered pav",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Egg_bhurji.jpg?width=400", false, false, 4.2, v),
                item("ss-9", "Chicken 65", "Snacks", 65, "Deep-fried spicy chicken bites, a South Indian favourite",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Chicken_65.jpg?width=400", false, true, 4.6, v)
        ));
        return v;
    }

    private Vendor spiceJunction() {
        Vendor v = Vendor.builder()
                .id("spice-junction").name("Spice Junction")
                .tagline("Wholesome North Indian thalis & curries")
                .cuisines("North Indian,Main Course,Punjabi")
                .rating(4.5).ratingCount(1560).deliveryTime(15).costForTwo(160)
                .location("Ground Floor, Block C")
                .banner("https://commons.wikimedia.org/wiki/Special:FilePath/Paneer_Butter_Masala.jpg?width=800")
                .logo("\uD83C\uDF5B").offer("30% OFF up to \u20B960").isPromoted(true)
                .build();
        v.setItems(List.of(
                item("sj-1", "Chole Bhature", "Main Course", 60, "Spicy chickpea curry with two fluffy bhaturas",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Chole_bhature.jpg?width=400", true, true, 4.6, v),
                item("sj-2", "Veg Biryani", "Main Course", 80, "Fragrant basmati rice with vegetables and spices",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Veg_Kaju_Biryani.jpg?width=400", true, true, 4.7, v),
                item("sj-3", "Rajma Chawal", "Main Course", 55, "Kidney bean curry served with steamed rice",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Rajma_Chawal.JPG?width=400", true, false, 4.3, v),
                item("sj-4", "Dal Tadka + Rice", "Main Course", 50, "Yellow dal with smoky tempering, served with rice",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Tadka_Dal.jpg?width=400", true, false, 4.2, v),
                item("sj-5", "Paneer Butter Masala", "Main Course", 75, "Creamy tomato-based paneer curry with 2 rotis",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Paneer_Butter_Masala.jpg?width=400", true, true, 4.8, v),
                item("sj-6", "Kadai Paneer + Naan", "Main Course", 80, "Paneer with bell peppers in spicy kadai masala",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Kadai_paneer_with_garlic_naan.jpg?width=400", true, false, 4.5, v),
                item("sj-7", "Egg Curry + Rice", "Main Course", 65, "Boiled eggs simmered in onion-tomato gravy",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Egg_curry.jpg?width=400", false, false, 4.3, v),
                item("sj-8", "Butter Chicken + Naan", "Main Course", 120, "Creamy tomato-butter chicken curry with naan",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Butter_chicken.jpg?width=400", false, true, 4.8, v),
                item("sj-9", "Chicken Biryani", "Main Course", 110, "Fragrant basmati rice layered with spiced chicken",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Hyderabadi_biryani.jpg?width=400", false, true, 4.7, v),
                item("sj-11", "Tandoori Chicken (Half)", "Main Course", 130, "Char-grilled chicken marinated in yogurt and spices",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Tandoori_chicken.jpg?width=400", false, true, 4.7, v)
        ));
        return v;
    }

    private Vendor chaiPoint() {
        Vendor v = Vendor.builder()
                .id("chai-point").name("Chai Point Express")
                .tagline("Chai, coolers & light bites all day long")
                .cuisines("Beverages,Desserts,Snacks")
                .rating(4.3).ratingCount(720).deliveryTime(6).costForTwo(60)
                .location("2nd Floor, Block A")
                .banner("https://commons.wikimedia.org/wiki/Special:FilePath/Masala_Chai.JPG?width=800")
                .logo("\u2615").offer("Buy 1 Get 1 on Chai").isPromoted(false)
                .build();
        v.setItems(List.of(
                item("cp-1", "Chai", "Beverages", 10, "Classic Indian spiced milk tea, freshly brewed",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Masala_Chai.JPG?width=400", true, true, 4.6, v),
                item("cp-2", "Cold Coffee", "Beverages", 30, "Chilled blended coffee with milk and sugar",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Homemade_Cold_Coffee(Indian_Style)-_Kolkata.jpg?width=400", true, true, 4.5, v),
                item("cp-3", "Lassi", "Beverages", 25, "Thick sweet yogurt drink, served chilled",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Lassi.jpg?width=400", true, false, 4.4, v),
                item("cp-4", "Fresh Lime Soda", "Beverages", 20, "Refreshing lime juice with soda, sweet or salted",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Nimbu_Soda_Or_Lemon_Soda.jpg?width=400", true, false, 4.2, v),
                item("cp-5", "Gulab Jamun (2 pc)", "Desserts", 25, "Soft milk dumplings soaked in rose-scented syrup",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Gulab_Jamun.jpg?width=400", true, false, 4.5, v),
                item("cp-6", "Biscuit Rusk (4 pc)", "Snacks", 15, "Crunchy toasted rusk, perfect with chai",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Cake_Rusk.jpg?width=400", true, false, 4.0, v),
                item("cp-7", "Egg Puff", "Snacks", 25, "Flaky pastry puff stuffed with spiced boiled egg",
                        "https://commons.wikimedia.org/wiki/Special:FilePath/Egg_puff.jpg?width=400", false, true, 4.3, v)
        ));
        return v;
    }

    private MenuItem item(String id, String name, String category, double price, String desc,
                           String image, boolean veg, boolean bestseller, double rating, Vendor vendor) {
        return MenuItem.builder()
                .id(id).name(name).category(category).price(price).description(desc)
                .image(image).veg(veg).bestseller(bestseller).rating(rating).vendor(vendor)
                .build();
    }

    private void seedStaff() {
        staffUserRepository.save(StaffUser.builder()
                .id("admin-1").name("Campus Admin").email("admin@canteenhub.in")
                .passwordHash(passwordEncoder.encode("admin123"))
                .role(StaffRole.ADMIN)
                .build());

        for (Vendor v : vendorRepository.findAll()) {
            staffUserRepository.save(StaffUser.builder()
                    .id("canteen-" + v.getId())
                    .name(v.getName() + " Manager")
                    .email("manager." + v.getId() + "@canteenhub.in")
                    .passwordHash(passwordEncoder.encode("canteen123"))
                    .role(StaffRole.CANTEEN)
                    .vendorId(v.getId())
                    .vendorName(v.getName())
                    .build());
        }
    }
}
