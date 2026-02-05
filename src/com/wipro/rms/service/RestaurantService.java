package com.wipro.rms.service;

import java.util.ArrayList;
import com.wipro.rms.entity.*;
import com.wipro.rms.util.*;

public class RestaurantService {

    private ArrayList<Customer> customers;
    private ArrayList<MenuItem> menu;
    private ArrayList<Order> orders;
    private int orderCounter = 1;

    public RestaurantService(ArrayList<Customer> customers,
                             ArrayList<MenuItem> menu,
                             ArrayList<Order> orders) {
        this.customers = customers;
        this.menu = menu;
        this.orders = orders;
    }

    public boolean validateCustomer(String customerId) throws InvalidCustomerException {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) {
                return true;
            }
        }
        throw new InvalidCustomerException();
    }

    public MenuItem validateMenuItem(String itemId) throws ItemNotAvailableException {
        for (MenuItem m : menu) {
            if (m.getItemId().equals(itemId) && m.isAvailable()) {
                return m;
            }
        }
        throw new ItemNotAvailableException();
    }

    public Order createOrder(String customerId) throws Exception {
        validateCustomer(customerId);
        Order order = new Order("O" + orderCounter++, customerId);
        orders.add(order);
        return order;
    }

    public void addItemToOrder(String orderId, String itemId, int qty) throws Exception {
        Order order = null;

        for (Order o : orders) {
            if (o.getOrderId().equals(orderId)) {
                order = o;
            }
        }

        if (order == null) {
            throw new OrderException();
        }

        MenuItem item = validateMenuItem(itemId);

        order.getItemIds().add(itemId);
        order.getQuantities().add(qty);

        double total = order.getTotalAmount();
        total += item.getPrice() * qty;
        order.setTotalAmount(total);
    }

    public double generateBill(String orderId) throws OrderException {
        for (Order o : orders) {
            if (o.getOrderId().equals(orderId)) {
                return o.getTotalAmount();
            }
        }
        throw new OrderException();
    }

    public void printOrderDetails(String orderId) {
        for (Order o : orders) {
            if (o.getOrderId().equals(orderId)) {
                System.out.println("Items: " + o.getItemIds());
                System.out.println("Quantities: " + o.getQuantities());
                System.out.println("Total Amount: Rs." + o.getTotalAmount());
            }
        }
    }
}
