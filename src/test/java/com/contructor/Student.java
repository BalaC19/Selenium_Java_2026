package com.contructor;

public class Student {

	String name;
	int age;
	
	public Student() {
		System.out.println("Default Constructor");
		name =" unknown";
		age = 0;
	}
	
	//parameterized constructor
	
	public Student(String n, int a) {
		
		System.out.println("parameterized constructor ");
	}
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s1 = new Student();
		System.out.println(s1.name);
		Student s2 = new Student("rama",25);
		
		//System.out.println(s2);
	}

}
