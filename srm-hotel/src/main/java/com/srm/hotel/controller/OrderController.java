package com.srm.hotel.controller;

import com.srm.hotel.model.Order;
import com.srm.hotel.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    // ─── CUSTOMER SIDE ───

    // PLACE a new order
    @PostMapping("/place")
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        Order saved = orderRepo.save(order);
        System.out.println("=== NEW ORDER RECEIVED #" + saved.getId() + " from " + saved.getCustomerName() + " ===");
        return ResponseEntity.ok(saved);
    }

    // TRACK a specific order by ID
    @GetMapping("/track/{id}")
    public ResponseEntity<Order> trackOrder(@PathVariable Long id) {
        return orderRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── HOTEL ADMIN SIDE ───

    // GET all orders (latest first)
    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderRepo.findAllByOrderByOrderTimeDesc();
    }

    // GET orders by status (PENDING, ACCEPTED, PREPARING, READY, DELIVERED)
    @GetMapping("/status/{status}")
    public List<Order> getByStatus(@PathVariable String status) {
        return orderRepo.findByStatusOrderByOrderTimeDesc(status.toUpperCase());
    }

    // GET dashboard summary counts
    @GetMapping("/summary")
    public Map<String, Long> getOrderSummary() {
        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("PENDING",    orderRepo.countByStatus("PENDING"));
        summary.put("ACCEPTED",   orderRepo.countByStatus("ACCEPTED"));
        summary.put("PREPARING",  orderRepo.countByStatus("PREPARING"));
        summary.put("READY",      orderRepo.countByStatus("READY"));
        summary.put("DELIVERED",  orderRepo.countByStatus("DELIVERED"));
        summary.put("TOTAL",      orderRepo.count());
        return summary;
    }

    // UPDATE order status (hotel accepts, prepares, delivers)
    @PatchMapping("/update-status/{id}")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id,
                                               @RequestParam String status) {
        Optional<Order> existing = orderRepo.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        Order order = existing.get();
        order.setStatus(status.toUpperCase());
        return ResponseEntity.ok(orderRepo.save(order));
    }

    // DELETE an order
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
        orderRepo.deleteById(id);
        return ResponseEntity.ok("Order deleted");
    }
}
