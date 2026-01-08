package com.contructor;

public class ConstructorConcept {

	public ConstructorConcept() {
		// default constructor

		System.out.println("I am default/implicit constructor");
	}

	public ConstructorConcept(int a, int b) {
		System.out.println("parameterized constructor");
	}

	public static void main(String[] args) {

		ConstructorConcept d = new ConstructorConcept(); // default constructor , object calling is not required
		ConstructorConcept cd = new ConstructorConcept(12, 32); // parameterized constructor

	}

}
