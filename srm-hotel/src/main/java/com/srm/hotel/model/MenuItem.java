package com.srm.hotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "menu_items")
@Data
@NoArgsConstructor
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;         // e.g. "Chicken Biriyani"
    private String category;     // e.g. "Biriyani", "Curry", "Snacks"
    private String type;         // "veg" or "nonveg"
    private double price;        // Today's price
    private double oldPrice;     // Old price (0 = no offer)
    private String description;  // Short description
    private String emoji;        // Display icon e.g. "🍛"
    private boolean available;   // true = visible on today's menu
    private boolean offerItem;   // true = show offer badge
    private String offerLabel;   // e.g. "Best Seller", "Today Only"
    private LocalDate addedDate;

    @PrePersist
    public void prePersist() {
        if (addedDate == null) addedDate = LocalDate.now();
    }
}
