package com.devayanee;

public class StringMutable {
	public static void main(String[] args) {
		//not thread safe
		StringBuilder sb = new StringBuilder("Java");
		sb.append("Programming");
		System.out.println(sb);

		//thread safe
		StringBuilder sb2 = new StringBuilder("Java");
		sb2.append("Programming");
		System.out.println(sb2);

	}

}
