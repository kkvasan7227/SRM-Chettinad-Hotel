package com.srm.hotel.controller;

import com.srm.hotel.model.MenuItem;
import com.srm.hotel.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")  // Allow frontend to call this API
public class MenuController {

    @Autowired
    private MenuItemRepository menuRepo;

    // ─── CUSTOMER SIDE ───

    // GET all available menu items (shown to customers)
    @GetMapping("/available")
    public List<MenuItem> getAvailableMenu() {
        return menuRepo.findByAvailableTrue();
    }

    // GET menu by category filter
    @GetMapping("/available/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        return menuRepo.findByAvailableTrueAndCategory(category);
    }

    // ─── HOTEL ADMIN SIDE ───

    // GET all menu items (including unavailable ones - for admin)
    @GetMapping("/all")
    public List<MenuItem> getAllMenu() {
        return menuRepo.findAll();
    }

    // ADD new menu item
    @PostMapping("/add")
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
        MenuItem saved = menuRepo.save(item);
        return ResponseEntity.ok(saved);
    }

    // UPDATE existing menu item (change price, availability, etc.)
    @PutMapping("/update/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable Long id,
                                                    @RequestBody MenuItem updated) {
        Optional<MenuItem> existing = menuRepo.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        MenuItem item = existing.get();
        item.setName(updated.getName());
        item.setCategory(updated.getCategory());
        item.setType(updated.getType());
        item.setPrice(updated.getPrice());
        item.setOldPrice(updated.getOldPrice());
        item.setDescription(updated.getDescription());
        item.setEmoji(updated.getEmoji());
        item.setAvailable(updated.isAvailable());
        item.setOfferItem(updated.isOfferItem());
        item.setOfferLabel(updated.getOfferLabel());
        return ResponseEntity.ok(menuRepo.save(item));
    }

    // TOGGLE availability (quick ON/OFF from admin panel)
    @PatchMapping("/toggle/{id}")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        Optional<MenuItem> existing = menuRepo.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        MenuItem item = existing.get();
        item.setAvailable(!item.isAvailable());
        return ResponseEntity.ok(menuRepo.save(item));
    }

    // DELETE menu item
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMenuItem(@PathVariable Long id) {
        menuRepo.deleteById(id);
        return ResponseEntity.ok("Item deleted successfully");
    }
}
