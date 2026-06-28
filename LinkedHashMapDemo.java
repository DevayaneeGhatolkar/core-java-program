package com.devayanee;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
	public static void main(String[] args) {
		 LinkedHashMap<Integer,String> names = new LinkedHashMap<Integer ,String>();
		    names.put(1,"Devayanee");
			names.put(15,"priti"); 
			names.put(14,"Gayatri");
			names.put(13,"sakshi");
			names.put(12,"sohail");
			names.put(11,"rahul");

			System.out.println(names);
	}
}
