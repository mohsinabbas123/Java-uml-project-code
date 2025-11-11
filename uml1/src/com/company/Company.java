package com.company;
import java.util.List;

public abstract class Company {
	
	 protected abstract List<Employee> getEmployees();

	   
	    public void createSoftware() {
	        System.out.println("\n--- " + this.getClass().getSimpleName() + " starts software development ---");

	        List<Employee> employees = getEmployees();
	        for (Employee e : employees) {
	            e.doWork();
	        }

	        System.out.println("--- " + this.getClass().getSimpleName() + " finished software development ---\n");
	    }
	}

