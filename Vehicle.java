package com.devayanee;

public class Vehicle {
	    String brand;

	    Vehicle(String brand) {
	        this.brand = brand;
	    }
	}

	class Main{
	    public static void main(String[] args) {
	        Car c = new Car("Tata", "Nexon");
	        c.display();
	    }
	}


	class Car extends Vehicle {
	    String model;

	    Car(String brand, String model) {
	        super(brand);
	        this.model = model;
	    }

	    void display() {
	        System.out.println("Brand: " + brand);
	        System.out.println("Model: " + model);
	    }
	}
	class Main{
	    public static void main(String[] args) {
	        Car c = new Car("Tata", "Nexon");
	        c.display();
	    }
	}
