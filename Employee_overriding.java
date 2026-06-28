package com.devayanee;

public class Employee_overriding {

	    void area(int side) {
	        System.out.println("Area of Square = " + (side * side));
	    }

	    void area(int length, int breadth) {
	        System.out.println("Area of Rectangle = " + (length * breadth));
	    }

	    public static void main(String[] args) {
	        Employee_overriding  a = new  Employee_overriding ();

	        a.area(5);
	        a.area(8, 4);
	    }
	}

