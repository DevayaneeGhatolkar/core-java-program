package com.devayanee;
class Women{
	void work() {
		System.out.println("womwn is working");
	}
}
class teacher extends Women {
	void work() {
		System.out.println("womwn is teaching");	
	}
}
public class PolymorphismDemo2 {
	public static void main(String[] args) {
		Women w = new Women();
		w.work();
	}

}
