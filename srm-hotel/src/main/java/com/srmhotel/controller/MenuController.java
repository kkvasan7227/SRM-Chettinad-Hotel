package com.srmhotel.controller;

import com.srmhotel.model.MenuItem;
import com.srmhotel.service.MenuService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    /** Customer: get only available items */
    @GetMapping
    public List<MenuItem> getAvailableMenu() {
        return menuService.getAllAvailable();
    }

    /** Hotel Admin: get ALL items (including unavailable) */
    @GetMapping("/all")
    public List<MenuItem> getAllMenu() {
        return menuService.getAll();
    }

    /** Hotel Admin: add new menu item */
    @PostMapping
    public ResponseEntity<MenuItem> addItem(@RequestBody MenuItem item) {
        return ResponseEntity.ok(menuService.add(item));
    }

    /** Hotel Admin: update existing item */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(@PathVariable String id, @RequestBody MenuItem item) {
        return menuService.update(id, item)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /** Hotel Admin: toggle available/unavailable (mark sold-out) */
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Map<String, String>> toggleAvailability(@PathVariable String id) {
        boolean ok = menuService.toggleAvailability(id);
        if (!ok) return ResponseEntity.notFound().build();
        String status = menuService.getById(id).map(m -> m.isAvailable() ? "available" : "unavailable").orElse("unknown");
        return ResponseEntity.ok(Map.of("id", id, "status", status));
    }

    /** Hotel Admin: delete item */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteItem(@PathVariable String id) {
        if (!menuService.delete(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("message", "Item deleted successfully"));
    }
}
