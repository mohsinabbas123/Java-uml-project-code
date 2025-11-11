package com.transport;

public class Transport {

	 private Engine engine;
	    private Driver driver;


	    public Transport(Engine engine, Driver driver) {
	        this.engine = engine;
	        this.driver = driver;
	    }

	  
	    public void deliver(String destination, String cargo) {
	        System.out.println("\nStarting delivery of '" + cargo + "' to " + destination + "...");
	        driver.navigate(destination);
	        engine.move();
	        System.out.println("Delivery completed successfully!\n");
	    }

	   
	    public void setEngine(Engine engine) {
	        this.engine = engine;
	    }

	    public void setDriver(Driver driver) {
	        this.driver = driver;
	    }
	}

