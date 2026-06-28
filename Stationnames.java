package com.devayanee;

import java.util.LinkedList;

public class Stationnames {
	public static void main(String[] args) {
		LinkedList<String>stations = new LinkedList<>();
		 stations.add("nagpur");
		 stations.add("wardha");
		 stations.add("chandhrapur");
		 stations.add("ballarshah");
		 stations.add("hyderabad");
		 stations.removeFirst();
		 System.out.println("updates station list:");
		 System.out.println(stations);
		 }
}
