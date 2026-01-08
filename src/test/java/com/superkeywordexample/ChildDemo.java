package com.superkeywordexample;

public class ChildDemo extends ParentDemo {
	
	String value = "QAAutomation";
	
	public ChildDemo() {
		
	}
	
	
	
	public void getdata() {
		
	//	System.out.println(value);
		System.out.println(super.value);
	}
	
	public void name() {
		super.name(); // to get parent class value 
		System.out.println("I am child");}
		
	public void myname() {
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//object creation
		
		
		ChildDemo cd = new ChildDemo();
		cd.getdata();
		cd.name();
	}

}
