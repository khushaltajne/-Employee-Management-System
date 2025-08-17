package com.java.oops.inheritance.Hierarchical_Inheritance;

public class Employee {
	

	    protected int employeeId;
	    protected String employeeName;
	    protected double salary;

	    Employee(int id , String name , double salary){
	    	if(id<0) {
	    		System.out.println("Invalid Employee Id");
	    		System.exit(0);
	    	}
	    	if(name== " " || name == "null") {
	    		System.out.println("Employee Name can't be null");
	    		System.exit(0);
	    	}
	    	if(salary < 0 ) {
	    		System.out.println("Salary can't be 0 or negative");
	    		System.exit(0);
	    	}
	        this.employeeId = id;
	        this.employeeName = name;
	        this.salary = salary;
	    }
	}

