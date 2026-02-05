package com.wipro.rms.entity;

public class Customer {
    private String customerId;
    private String customerName;
    private String contactNumber;

    public Customer(String customerId, String customerName, String contactNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.contactNumber = contactNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}
