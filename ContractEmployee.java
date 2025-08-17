package com.java.oops.inheritance.Hierarchical_Inheritance;

public class ContractEmployee extends Employee {
	
        protected int contractDuration;

        ContractEmployee(int id , String name , double salary , int contractDuration){
            super(id,name,salary);
            this.contractDuration = contractDuration;
        }

       public String toString(){
        return "PermanentEmployee [employeeId="+employeeId +", employeeName="+ employeeName+", "
        		+ "employeeSalary= "+salary + ", contractDuration = "+this.contractDuration+"]";
    } 
}

