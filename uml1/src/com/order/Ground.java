package com.order;

public class Ground implements Shipping {
	@Override
    public double getCost(Order order) {
        // Encapsulated logic for Ground shipping cost:
        // // Free ground delivery on big orders.
        // if (order.getTotal() > 100) { return 0; }
        // // $1.5 per kilogram, but $10 minimum.
        // return max(10, order.getTotalWeight() * 1.5)
        
        if (order.getTotal() > 100) {
            return 0; // Free shipping for large orders
        }
        double cost = order.getTotalWeight() * 1.5;
        return Math.max(10.0, cost); // $10 minimum
    }

    @Override
    public String getDate(Order order) {
        // Dummy implementation for date estimation
        return "4-7 business days (Ground)";
    }

}
