package com.wipro.rms.entity;

public class MenuItem {
    private String itemId;
    private String itemName;
    private double price;
    private boolean isAvailable;

    public MenuItem(String itemId, String itemName, double price, boolean isAvailable) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
