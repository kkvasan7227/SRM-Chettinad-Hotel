package com.srmhotel.model;

public class MenuItem {

    private String id;
    private String name;
    private String description;
    private double price;
    private Double oldPrice;
    private String emoji;
    private String category;   // biriyani, veg, nonveg, special
    private boolean veg;
    private String badge;      // Best Seller, Popular, Chef's Special, etc.
    private boolean available;

    public MenuItem() {}

    public MenuItem(String id, String name, String description, double price,
                    Double oldPrice, String emoji, String category,
                    boolean veg, String badge) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.oldPrice = oldPrice;
        this.emoji = emoji;
        this.category = category;
        this.veg = veg;
        this.badge = badge;
        this.available = true;
    }

    // ── Getters & Setters ──────────────────────────────────────
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Double getOldPrice() { return oldPrice; }
    public void setOldPrice(Double oldPrice) { this.oldPrice = oldPrice; }

    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isVeg() { return veg; }
    public void setVeg(boolean veg) { this.veg = veg; }

    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
