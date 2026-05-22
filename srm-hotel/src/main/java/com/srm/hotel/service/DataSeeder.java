package com.srm.hotel.service;

import com.srm.hotel.model.MenuItem;
import com.srm.hotel.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private MenuItemRepository menuRepo;

    @Override
    public void run(String... args) {
        // Only seed if no data exists
        if (menuRepo.count() > 0) return;

        // Seed default menu items
        addItem("Chicken Biriyani",    "Biriyani", "nonveg", 140, 170,
                "Aromatic basmati rice slow-cooked with tender chicken in rich Chettinad masala.", "🍗", true, true, "Best Seller");

        addItem("Veg Biriyani",        "Biriyani", "veg",    110, 130,
                "Fragrant rice layered with seasonal vegetables and whole spices.", "🥦", true, true, "Popular");

        addItem("Egg Biriyani",        "Biriyani", "nonveg",  70,  90,
                "Classic biriyani topped with perfectly spiced boiled eggs.", "🥚", true, true, "Value Pick");

        addItem("Mutton Biriyani",     "Biriyani", "nonveg", 180, 210,
                "Slow-cooked succulent mutton with aromatic spices and fresh herbs.", "🍖", true, true, "Chef's Special");

        addItem("Chettinad Chicken",   "Curry",    "nonveg", 120,   0,
                "Fiery bold curry with freshly ground Chettinad spice blend.", "🍛", true, false, "");

        addItem("Parotta + Kurma",     "Bread",    "veg",     80,   0,
                "Flaky layered parotta served with aromatic veg kurma gravy.", "🫓", true, true, "Fresh Daily");

        addItem("Fish Curry Rice",     "Rice",     "nonveg", 160, 180,
                "Fresh fish cooked in tangy tomato-tamarind Chettinad gravy.", "🐟", true, true, "Today Only");

        addItem("Sambar Sadam",        "Rice",     "veg",     60,   0,
                "Hot rice mixed with dal sambar, ghee-drizzled perfection.", "🍚", true, false, "");

        addItem("Prawn Masala Rice",   "Rice",     "nonveg", 200, 230,
                "Juicy prawns in bold Chettinad masala served with flavoured rice.", "🦐", true, true, "Special");

        System.out.println("✅ Default menu seeded successfully!");
    }

    private void addItem(String name, String category, String type, double price, double oldPrice,
                         String desc, String emoji, boolean available, boolean offer, String label) {
        MenuItem item = new MenuItem();
        item.setName(name);
        item.setCategory(category);
        item.setType(type);
        item.setPrice(price);
        item.setOldPrice(oldPrice);
        item.setDescription(desc);
        item.setEmoji(emoji);
        item.setAvailable(available);
        item.setOfferItem(offer);
        item.setOfferLabel(label);
        menuRepo.save(item);
    }
}
