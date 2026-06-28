package com.devayanee;

public class Constructordemo {
	
		 Constructordemo()
		 {
			 System.out.println("hello im constructor");
		 }
		 Constructordemo(String name)
		 {
			 System.out.println("hello im constructor");
	 }		
		 Constructordemo(int a){
			 System.out.println(a);
		 }

		 public static void main(String[] args) {

			 Constructordemo obj = new  Constructordemo ();
			 Constructordemo obj1= new  Constructordemo ("devayaneee");
		     Constructordemo obj2= new  Constructordemo (17);
		     
			}
		
	}
