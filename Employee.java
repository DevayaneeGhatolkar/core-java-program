package com.devayanee;

public class Employee {
		 private int Employeeid;
		 private String Employeename;
		 private int Employeesalary;
		 
		 
		 public int getEmployeeid() {
			return Employeeid;
		}


		 public void setEmployeeid(int employeeid) {
			 Employeeid = employeeid;
		 }


		 public String getEmployeename() {
			 return Employeename;
		 }


		 public void setEmployeename(String employeename) {
			 Employeename = employeename;
		 }


		 public int getEmployeesalary() {
			 return Employeesalary;
		 }


		 public void setEmployeesalary(int employeesalary) {
			 Employeesalary = employeesalary;
		 }


		 public static void main(String[] args) {
			Employee e = new Employee();
			e.setEmployeeid(57);
			e.setEmployeename("devayanee");
		    e.setEmployeesalary(10000);
		    
		    System.out.println(e.getEmployeeid());
		    System.out.println(e.getEmployeename()); 
		    System.out.println(e.getEmployeesalary());
		 }
}
		    
