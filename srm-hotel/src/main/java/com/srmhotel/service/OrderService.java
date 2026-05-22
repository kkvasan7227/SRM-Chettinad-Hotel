package com.srmhotel.service;

import com.srmhotel.model.Order;
import com.srmhotel.model.Order.Status;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final Map<String, Order> orderStore = new ConcurrentHashMap<>();
    private final AtomicInteger counter = new AtomicInteger(1);

    // ── Place a new order ─────────────────────────────────────
    public Order placeOrder(Order order) {
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String orderId = "SRM-" + dateStr + "-" + String.format("%04d", counter.getAndIncrement());
        order.setOrderId(orderId);
        order.setStatus(Status.PENDING);
        order.calculateTotal();
        order.stampPlacedAt();
        orderStore.put(orderId, order);
        return order;
    }

    // ── Get all orders (hotel view) ───────────────────────────
    public List<Order> getAllOrders() {
        return orderStore.values().stream()
            .sorted(Comparator.comparing(Order::getPlacedAt).reversed())
            .collect(Collectors.toList());
    }

    // ── Get orders by status ──────────────────────────────────
    public List<Order> getOrdersByStatus(Status status) {
        return orderStore.values().stream()
            .filter(o -> o.getStatus() == status)
            .sorted(Comparator.comparing(Order::getPlacedAt).reversed())
            .collect(Collectors.toList());
    }

    // ── Get a single order ────────────────────────────────────
    public Optional<Order> getOrder(String orderId) {
        return Optional.ofNullable(orderStore.get(orderId));
    }

    // ── Update status ─────────────────────────────────────────
    public Optional<Order> updateStatus(String orderId, Status newStatus) {
        Order order = orderStore.get(orderId);
        if (order == null) return Optional.empty();
        order.setStatus(newStatus);
        order.stampUpdatedAt();
        return Optional.of(order);
    }

    // ── Summary stats (for hotel dashboard) ──────────────────
    public Map<String, Object> getDailySummary() {
        List<Order> all = new ArrayList<>(orderStore.values());
        long total    = all.size();
        long pending  = all.stream().filter(o -> o.getStatus() == Status.PENDING).count();
        long preparing = all.stream().filter(o -> o.getStatus() == Status.PREPARING ||
                                                   o.getStatus() == Status.CONFIRMED).count();
        long delivered = all.stream().filter(o -> o.getStatus() == Status.DELIVERED).count();
        long cancelled = all.stream().filter(o -> o.getStatus() == Status.CANCELLED).count();
        double revenue = all.stream()
            .filter(o -> o.getStatus() != Status.CANCELLED)
            .mapToDouble(Order::getTotalAmount).sum();

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalOrders",    total);
        summary.put("pending",        pending);
        summary.put("preparing",      preparing);
        summary.put("delivered",      delivered);
        summary.put("cancelled",      cancelled);
        summary.put("totalRevenue",   Math.round(revenue * 100.0) / 100.0);
        return summary;
    }

    // ── Track by phone (customer status check) ────────────────
    public List<Order> getOrdersByPhone(String phone) {
        return orderStore.values().stream()
            .filter(o -> phone.equals(o.getCustomerPhone()))
            .sorted(Comparator.comparing(Order::getPlacedAt).reversed())
            .collect(Collectors.toList());
    }
}
