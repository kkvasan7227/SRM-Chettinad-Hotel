package com.srmhotel.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Order {

    public enum Status { PENDING, CONFIRMED, PREPARING, READY, DELIVERED, CANCELLED }

    private String orderId;
    private String customerName;
    private String customerPhone;
    private String tableNumber;       // or "Home Delivery"
    private String deliveryAddress;   // filled only for delivery
    private List<OrderItem> items;
    private double totalAmount;
    private Status status;
    private String placedAt;
    private String updatedAt;
    private String notes;

    public Order() {}

    // ── Nested class for each line item ──────────────────────
    public static class OrderItem {
        private String menuItemId;
        private String menuItemName;
        private int quantity;
        private double unitPrice;
        private double subtotal;

        public OrderItem() {}
        public OrderItem(String menuItemId, String menuItemName, int quantity, double unitPrice) {
            this.menuItemId   = menuItemId;
            this.menuItemName = menuItemName;
            this.quantity     = quantity;
            this.unitPrice    = unitPrice;
            this.subtotal     = quantity * unitPrice;
        }

        public String getMenuItemId()   { return menuItemId; }
        public void setMenuItemId(String v) { menuItemId = v; }

        public String getMenuItemName() { return menuItemName; }
        public void setMenuItemName(String v) { menuItemName = v; }

        public int getQuantity()        { return quantity; }
        public void setQuantity(int v)  { quantity = v; }

        public double getUnitPrice()    { return unitPrice; }
        public void setUnitPrice(double v) { unitPrice = v; }

        public double getSubtotal()     { return subtotal; }
        public void setSubtotal(double v) { subtotal = v; }
    }

    // ── Helpers ───────────────────────────────────────────────
    public void calculateTotal() {
        this.totalAmount = items == null ? 0 :
            items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public void stampPlacedAt() {
        this.placedAt = LocalDateTime.now().format(FMT);
        this.updatedAt = this.placedAt;
    }

    public void stampUpdatedAt() {
        this.updatedAt = LocalDateTime.now().format(FMT);
    }

    // ── Getters & Setters ──────────────────────────────────────
    public String getOrderId()   { return orderId; }
    public void setOrderId(String v) { orderId = v; }

    public String getCustomerName()  { return customerName; }
    public void setCustomerName(String v) { customerName = v; }

    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String v) { customerPhone = v; }

    public String getTableNumber()   { return tableNumber; }
    public void setTableNumber(String v) { tableNumber = v; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String v) { deliveryAddress = v; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> v) { items = v; }

    public double getTotalAmount()   { return totalAmount; }
    public void setTotalAmount(double v) { totalAmount = v; }

    public Status getStatus()        { return status; }
    public void setStatus(Status v)  { status = v; }

    public String getPlacedAt()      { return placedAt; }
    public void setPlacedAt(String v) { placedAt = v; }

    public String getUpdatedAt()     { return updatedAt; }
    public void setUpdatedAt(String v) { updatedAt = v; }

    public String getNotes()         { return notes; }
    public void setNotes(String v)   { notes = v; }
}
