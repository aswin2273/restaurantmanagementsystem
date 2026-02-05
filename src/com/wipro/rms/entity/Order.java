package com.wipro.rms.entity;

import java.util.ArrayList;

public class Order {
    private String orderId;
    private String customerId;
    private ArrayList<String> itemIds = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();
    private double totalAmount;

    public Order(String orderId, String customerId) {
        this.orderId = orderId;
        this.customerId = customerId;
    }

    public String getOrderId() {
        return orderId;
    }

    public ArrayList<String> getItemIds() {
        return itemIds;
    }

    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
