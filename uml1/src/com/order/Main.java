package com.order;

import java.util.List;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
        // 1. Create an order: total $120.00, weight 5 kg
        // This is a "big order" and qualifies for free ground shipping.
        Order bigOrder = new Order(120.0, 5.0);
        System.out.println("--- Big Order (Total > $100) ---");
        
        // 2. Set/Use Ground Shipping Strategy
        bigOrder.setShippingType(new Ground());
        System.out.println("Selected Shipping: Ground");
        System.out.println("Shipping Cost: $" + bigOrder.getShippingCost());
        System.out.println("Delivery Date: " + bigOrder.getShippingDate());
        
        System.out.println("\n");
        
        // 3. Change Strategy to Air Shipping at runtime
        bigOrder.setShippingType(new Air()); 
        System.out.println("Selected Shipping: Air");
        System.out.println("Shipping Cost: $" + bigOrder.getShippingCost());
        System.out.println("Delivery Date: " + bigOrder.getShippingDate());
        
        System.out.println("\n--------------------------------\n");

        // 4. Create another order: total $50.00, weight 5 kg
        // This is NOT a "big order".
        Order smallOrder = new Order(50.0, 5.0);
        smallOrder.setShippingType(new Ground());
        System.out.println("--- Small Order (Total = $50) ---");
        
        // Ground Cost: max(10, 5kg * 1.5) = max(10, 7.5) = $10.00
        System.out.println("Selected Shipping: Ground");
        System.out.println("Shipping Cost: $" + smallOrder.getShippingCost()); 
    }
}


