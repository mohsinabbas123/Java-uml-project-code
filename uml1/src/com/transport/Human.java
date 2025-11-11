package com.transport;

public class Human implements Driver {
	 @Override
	    public void navigate(String destination) {
	        System.out.println("Human driver: navigating manually to " + destination + ".");
	    }
	}

