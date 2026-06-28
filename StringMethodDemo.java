package com.devayanee;

public class StringMethodDemo {
	public static void main(String[] args) {
		String text = "hello java world";
		System.out.println("Original string:" + text);
		System.out.println("Length:" + text.length());
		System.out.println("Uppercase:" + text.toUpperCase());
		System.out.println("Lowercase:" + text.toLowerCase());
		System.out.println("Character at index 4:" + text.charAt(4));
		System.out.println("Contains 'Java':" + text.contains("Java"));
		System.out.println("Start with 'Hello':" +text.startsWith("Hello"));
		System.out.println("Ends with 'world' : " + text.endsWith("world"));
		System.out.println("Index of Java:" +text.indexOf("0"));
		System.out.println("Last Index of'o':" +text.lastIndexOf("o"));
		System.out.println("Substring(6):" +text.substring(6));
		System.out.println("Substring(6,10):" +text.substring(10));
		String s1 = "Java";
		String s2= "Java";
		System.out.println("Equals:" + s1.equals(s2));
		System.out.println("Equals Ignore Case:" + "JAVA". equalsIgnoreCase("java"));
		System.out.println("Replace:" +text.replace("java","python"));
		System.out.println("is empty:" +text.isEmpty());
		String spaces="java";
		System.out.println("Trim:" +spaces.trim()+"'");
		String fruits="Apple,Mango,Banana";
		String[]arr= fruits.split(",");
		System.out.println("split result:");
		for(String fruit : arr) {
			System.out.println(fruit);
		}
		String joined = String.join("-","java","python","c");
		System.out.println("jpin:"+joined);
		System.out.println("repect:"+"hi".repeat(3));

	
	}

}
