package com.devayanee;

import java.util.Stack;

public class Browser_history {
	public static void main(String[] args) {
		Stack<String>history = new Stack<>();
		history.add("google");
		history.add("youtube");
		history.add("facebook");
	    history.add("instagram");
		
	    System.out.println("Current page:" + history.peek());
	    
		 history.pop();
		 
		 System.out.println("remainig histroy:" + history);
		
		 }
}


