package com.company;


import java.util.Arrays;
import java.util.List;

public class GameDevCompany extends Company {
	  @Override
	    protected List<Employee> getEmployees() {
	        return Arrays.asList(
	                new Designer(),
	                new Artist(),
	                new Programmer(),
	                new Tester()
	        );
	    }

}
