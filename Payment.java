package com.devayanee;

abstract class Payment {
abstract void pay();
	}

	class UPIPayment extends Payment {

	    @Override
	    void pay() {
	        System.out.println("Payment Successful through UPI.");
	    }

	    public static void main(String[] args) {
	        Payment p = new UPIPayment();
	        p.pay();
	    }
	}
