package com.order;

public class Air implements Shipping{
	@Override
    public double getCost(Order order) {
        
        double cost = order.getTotalWeight() * 5.0; 
        return Math.max(25.0, cost); 
    }

    @Override
    public String getDate(Order order) {
      
        return "1-2 business days (Air)";
    }

}
