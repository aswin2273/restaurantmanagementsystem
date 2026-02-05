package com.wipro.rms.main; 
 
import java.util.ArrayList; 
import com.wipro.rms.entity.*; 
import com.wipro.rms.service.RestaurantService; 
import com.wipro.rms.util.*; 
 
public class Main { 
 
    public static void main(String[] args) { 
 
        ArrayList<Customer> customers = new ArrayList<>(); 
        customers.add(new Customer("C001", "Ankit Sharma", "9876543210")); 
        customers.add(new Customer("C002", "Priya Singh", "9123456780")); 
 
        ArrayList<MenuItem> menu = new ArrayList<>(); 
        menu.add(new MenuItem("I101", "Veg Burger", 120.0, true)); 
        menu.add(new MenuItem("I102", "Paneer Tikka", 180.0, true)); 
        menu.add(new MenuItem("I103", "Cold Coffee", 90.0, false)); 
 
        ArrayList<Order> orders = new ArrayList<>(); 
 
        RestaurantService service = new RestaurantService(customers, menu, orders); 
 
        try { 
 
            Order order = service.createOrder("C001"); 
            service.addItemToOrder(order.getOrderId(), "I101", 2); 
            service.addItemToOrder(order.getOrderId(), "I102", 1); 
 
            double total = service.generateBill(order.getOrderId()); 
            System.out.println("Order Placed Successfully!"); 
            System.out.println("Order ID   : " + order.getOrderId()); 
            System.out.println("Total Bill : Rs." + total); 
 
            System.out.println("\n--- Order Details ---"); 
            service.printOrderDetails(order.getOrderId()); 
 
        } catch (InvalidCustomerException ice) { 
            System.out.println(ice.toString()); 
        } catch (ItemNotAvailableException ina) { 
            System.out.println(ina.toString()); 
        } catch (OrderException oe) { 
            System.out.println(oe.toString()); 
        } catch (Exception ex) { 
            System.out.println("Unexpected Error: " + ex.toString()); 
        } 
    } 
}