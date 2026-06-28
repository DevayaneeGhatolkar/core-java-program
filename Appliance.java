package com.devayanee;

 
	public abstract class Appliance {

	    abstract void start();

	    public static void main(String[] args) {
	        Appliance a = new WashingMachine();
	        a.start();
	    }
	}

	class WashingMachine extends Appliance {

	    @Override
	    void start() {
	        System.out.println("Washing Machine Started.");
	    }
	}