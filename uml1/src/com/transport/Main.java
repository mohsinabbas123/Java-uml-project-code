package com.transport;

public class Main {

	public static void main(String[] args) {

       
        Engine combustion = new CombustionEngine();
        Engine electric = new ElectricEngine();

        Driver human = new Human();
        Driver robot = new Robot();

      
        Transport car = new Transport(combustion, human);
        car.deliver("Karachi", "Food Supplies");

       
        car.setEngine(electric);
        car.setDriver(robot);
        car.deliver("Lahore", "Medical Equipment");

        
        Transport electricVan = new Transport(new ElectricEngine(), new Human());
        electricVan.deliver("Islamabad", "Electronic Goods");
    }
}
