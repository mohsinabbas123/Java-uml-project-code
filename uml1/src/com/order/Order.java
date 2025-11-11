package com.order;
import java.util.List;

public class Order {
	// --- Attributes from UML ---
    private List<Object> lineItems; 
    // Composition: Order HAS-A Shipping strategy
    private Shipping shipping; 
    private double total; // Assuming pre-calculated total for simplicity
    private double totalWeight; // Assuming pre-calculated weight

    // --- Constructor & Setters ---
    public Order(double total, double totalWeight) {
        this.total = total;
        this.totalWeight = totalWeight;
        // Default strategy for initialization (can be set later)
        this.shipping = new Ground(); 
    }

    // Method to set/change the strategy at runtime (setShippingType(Shipping))
    public void setShippingType(Shipping newShipping) {
        // Weak Dependency: The Order class depends on the *interface*, 
        // not the concrete implementation of newShipping.
        this.shipping = newShipping;
    }

    // --- Methods from UML ---
    public double getTotal() {
        return total;
    }

    public double getTotalWeight() {
        return totalWeight;
    }

    public double getShippingCost() {
        // Delegation: Order delegates the task to the current strategy object.
        return shipping.getCost(this); 
    }

    public String getShippingDate() {
        // Delegation: Order delegates the task to the current strategy object.
        return shipping.getDate(this); 
    }
    
    // ... other methods ...

}
