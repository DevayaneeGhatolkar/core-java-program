package com.devayanee;

	import java.util.ArrayList;

	public class CityList {
	    public static void main(String[] args) {
	      
	        ArrayList<String> cities = new ArrayList<>();
	        
	        cities.add("London");
	        cities.add("Tokyo");
	        cities.add("New York");
	        cities.add("Paris");
	        cities.add("Dubai");
	        
	        System.out.println("Cities in the list: " + cities);

	        System.out.println("Total number of cities: " + cities.size());
	    }
	}


