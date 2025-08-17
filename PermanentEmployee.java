package com.java.oops.inheritance.Hierarchical_Inheritance;

public class PermanentEmployee extends Employee {
	

	    protected double providentfund;

	    public PermanentEmployee(int id, String name, double salary) {
			super(id, name, salary);
			providentfund=salary * 0.12;
		}
	    	
	    


		@Override
		public String toString() {
			return "PermanentEmployee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", salary="
					+ salary + ", providentfund=" + providentfund + "]";
		}

		public void netSalary(){
	        System.out.println("Net Salary: "+ (salary+providentfund));
	    }
	}

