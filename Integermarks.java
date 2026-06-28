package com.devayanee;

    import java.util.ArrayList;
	public class Integermarks {
	
	    public static void main(String[] args) {
	       
	        ArrayList<Integer> marks = new ArrayList<>();
	        
	        marks.add(85);
	        marks.add(90);
	        marks.add(78);
	        marks.add(92);
	        marks.add(88);

	        marks.set(2, 95);
	       
	        System.out.println("Final list of marks: " + marks);
	    }
	}

