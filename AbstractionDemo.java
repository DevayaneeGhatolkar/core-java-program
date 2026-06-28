package com.devayanee;
abstract class ATM{
	abstract void withdraw();
}
class HDFC  extends ATM{
	void withdraw(){
		System.out.println("menoy without sucessfully");
	}
}

public class AbstractionDemo {
public static void main(String[] args) {
	ATM m= new HDFC ();
	m.withdraw();
}
}
