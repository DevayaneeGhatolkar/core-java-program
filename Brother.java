package com.devayanee;

//hierarichal inheritance
class parent{
	public void house() {
		System.out.println	("2bhk");
	}
}
class sister extends parent{

}
class sister2 extends parent{

}


public class Brother extends parent {
	public static void main(String[] args) {
		Brother obj = new Brother();
		obj.house();
	}
}