package com.srm.hotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Customer Info
    private String customerName;
    private String customerPhone;
    private String customerAddress;

    // Order Details (stored as JSON string for simplicity)
    @Column(length = 2000)
    private String orderItems;   // e.g. "[{name:'Biriyani', qty:2, price:140}]"

    private double totalAmount;
    private String paymentMode;  // "Cash on Delivery" or "Online"

    // Status: PENDING → ACCEPTED → PREPARING → READY → DELIVERED
    private String status;

    // Notes from customer
    private String specialNotes;

    // Order type
    private String orderType;    // "Delivery" or "Dine-In" or "Takeaway"

    private LocalDateTime orderTime;

    @PrePersist
    public void prePersist() {
        if (orderTime == null) orderTime = LocalDateTime.now();
        if (status == null) status = "PENDING";
    }
}
