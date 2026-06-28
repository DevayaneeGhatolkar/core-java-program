package com.devayanee;

import java.util.LinkedList;

public class Mobile_brands {
	public static void main(String[] args) {
		LinkedList<String>brands = new LinkedList<>();
		 brands.add("samsung");
		 brands.add("apple");
		 brands.add("oneplus");
		 brands.add("vivo");
		 brands.add("redmi");
		
		 System.out.println("First brand:" + brands.getFirst());
		 System.out.println("last brand:" + brands.getLast());
		 System.out.println("complete list:" +brands);
		 }
}

