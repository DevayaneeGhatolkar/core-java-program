package com.devayanee;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		    Stack<String> Books = new Stack<String>();
		    Books.add("maths");
			Books.add("english"); 
			Books.add("history");
			
			System.out.println("Books in Stack:"+ Books);
			//top book
			System.out.println(" top Books :"+ Books.peek());
			//remove book
			System.out.println("removed Book:"+ Books.pop());
			System.out.println(" removed Books:"+ Books.pop());
			//remaining  book
			System.out.println("remaining Books:"+ Books);

	}
}

