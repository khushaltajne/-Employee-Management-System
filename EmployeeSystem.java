package com.java.oops.inheritance.Hierarchical_Inheritance;


import java.util.Scanner;

	public class EmployeeSystem {
	    public static void main(String [] args){
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter permanent employee Id : ");
	        int id  = Integer.parseInt(sc.next());
	        
	        System.out.print("Enter permanent employee Name :");
	        String name  = sc.next();
	        
	        System.out.print("Enter permanent employee Salary :");
	        double salary = Double.parseDouble(sc.next
	        ());

	        PermanentEmployee e1 = new PermanentEmployee(id , name ,salary);
	        System.out.println(e1);
	        e1.netSalary();
	        
	        System.out.println("===========================================================================");
	        
	        System.out.print("Enter contract employee Id :");
	        int id1  = Integer.parseInt(sc.next());
	        
	        System.out.print("Enter contract employee Name :");
	        String name1  = sc.next();
	        
	        System.out.print("Enter contract employee Salary :");
	        double salary1 = Double.parseDouble(sc.next
	        ());
	        
	        System.out.print("Enter contract duration in year :");
	        int contractDuration = Integer.parseInt(sc.next());

	      
	       
	        ContractEmployee e2 = new ContractEmployee(id1 , name1 ,salary1 , contractDuration);
	        System.out.println(e2);
	        
	        sc.close();
	    }
	}

