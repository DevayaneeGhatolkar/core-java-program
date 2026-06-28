package com.devayanee;

public class AreaCalculator {

	    void area(int side) {
	        System.out.println("Area of Square = " + (side * side));
	    }

	    void area(int length, int breadth) {
	        System.out.println("Area of Rectangle = " + (length * breadth));
	    }

	    public static void main(String[] args) {
	        AreaCalculator a = new AreaCalculator();

	        a.area(5);
	        a.area(8, 4);
	    }
	
}
