package com.devayanee;

import java.util.LinkedList;
import java.util.Queue;

public class Bus_customer {
	
	    public static void main(String[] args) {
	        Queue<String> passengers = new LinkedList<>();

	        passengers.add("Rahul");
	        passengers.add("Priya");
	        passengers.add("Amit");
	        passengers.add("Sneha");
	        passengers.add("Rohan");

	        System.out.println("Total Passengers: " + passengers.size());

	        passengers.poll();

	        System.out.println("Remaining Passengers: " + passengers);
	    }
}
