package com.srmhotel.controller;

import com.srmhotel.model.Order;
import com.srmhotel.model.Order.Status;
import com.srmhotel.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /** Customer: place a new order */
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        return ResponseEntity.ok(orderService.placeOrder(order));
    }

    /** Hotel Admin: get ALL orders */
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    /** Hotel Admin: get orders filtered by status */
    @GetMapping("/status/{status}")
    public List<Order> getByStatus(@PathVariable String status) {
        return orderService.getOrdersByStatus(Status.valueOf(status.toUpperCase()));
    }

    /** Hotel Admin: get dashboard summary */
    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        return orderService.getDailySummary();
    }

    /** Hotel Admin: update order status */
    @PatchMapping("/{orderId}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable String orderId,
            @RequestBody Map<String, String> body) {
        Status newStatus;
        try {
            newStatus = Status.valueOf(body.get("status").toUpperCase());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid status value"));
        }
        return orderService.updateStatus(orderId, newStatus)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /** Customer: track own orders by phone number */
    @GetMapping("/track/{phone}")
    public List<Order> trackByPhone(@PathVariable String phone) {
        return orderService.getOrdersByPhone(phone);
    }

    /** Customer / Hotel: get a single order */
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable String orderId) {
        return orderService.getOrder(orderId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}
