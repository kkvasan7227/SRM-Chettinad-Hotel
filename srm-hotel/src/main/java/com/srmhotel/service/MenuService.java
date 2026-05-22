package com.srmhotel.service;

import com.srmhotel.model.MenuItem;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class MenuService {

    private final Map<String, MenuItem> menuStore = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(100);

    public MenuService() {
        loadDefaultMenu();
    }

    // ── Default menu items ────────────────────────────────────
    private void loadDefaultMenu() {
        add(new MenuItem("M001", "Chicken Biriyani",
            "Aromatic basmati rice slow-cooked with tender chicken in rich Chettinad masala.",
            140, 170.0, "🍗", "biriyani,nonveg", false, "Best Seller"));

        add(new MenuItem("M002", "Veg Biriyani",
            "Fragrant rice layered with seasonal vegetables and whole spices. Light yet filling.",
            110, 130.0, "🥦", "biriyani,veg", true, "Popular"));

        add(new MenuItem("M003", "Egg Biriyani",
            "Classic biriyani topped with perfectly spiced boiled eggs. Simple and satisfying.",
            70, 90.0, "🥚", "biriyani", false, "Value Pick"));

        add(new MenuItem("M004", "Mutton Biriyani",
            "Slow-cooked succulent mutton with aromatic spices and fresh herbs.",
            180, 210.0, "🍖", "biriyani,nonveg,special", false, "Chef's Special"));

        add(new MenuItem("M005", "Chettinad Chicken Curry",
            "Fiery and bold curry made with freshly ground Chettinad spice blend.",
            120, null, "🍛", "nonveg,special", false, null));

        add(new MenuItem("M006", "Parotta + Kurma",
            "Flaky layered parotta served with aromatic veg kurma gravy.",
            80, null, "🫓", "veg", true, "Fresh Daily"));

        add(new MenuItem("M007", "Fish Curry Rice",
            "Fresh fish cooked in tangy tomato-tamarind Chettinad gravy with steamed rice.",
            160, 180.0, "🐟", "nonveg,special", false, "Today Only"));

        add(new MenuItem("M008", "Sambar Sadam",
            "Comfort food — hot rice mixed with dal sambar, ghee-drizzled perfection.",
            60, null, "🍚", "veg", true, null));
    }

    // ── CRUD operations ───────────────────────────────────────

    public List<MenuItem> getAllAvailable() {
        return menuStore.values().stream()
            .filter(MenuItem::isAvailable)
            .sorted(Comparator.comparing(MenuItem::getName))
            .collect(Collectors.toList());
    }

    public List<MenuItem> getAll() {
        return menuStore.values().stream()
            .sorted(Comparator.comparing(MenuItem::getName))
            .collect(Collectors.toList());
    }

    public Optional<MenuItem> getById(String id) {
        return Optional.ofNullable(menuStore.get(id));
    }

    public MenuItem add(MenuItem item) {
        if (item.getId() == null || item.getId().isBlank()) {
            item.setId("M" + idCounter.getAndIncrement());
        }
        menuStore.put(item.getId(), item);
        return item;
    }

    public Optional<MenuItem> update(String id, MenuItem updated) {
        if (!menuStore.containsKey(id)) return Optional.empty();
        updated.setId(id);
        menuStore.put(id, updated);
        return Optional.of(updated);
    }

    public boolean toggleAvailability(String id) {
        MenuItem item = menuStore.get(id);
        if (item == null) return false;
        item.setAvailable(!item.isAvailable());
        return true;
    }

    public boolean delete(String id) {
        return menuStore.remove(id) != null;
    }
}
