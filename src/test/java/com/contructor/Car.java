package com.contructor;

public class Car {
	
	String model;
	public Car(String modelName) {
		System.out.println("Constructor called!");
		this.model = modelName;
	}
	
	public static void main (String[]args) {
		Car car1 = new Car("Honda");
		System.out.println(car1.model);
	}

}
