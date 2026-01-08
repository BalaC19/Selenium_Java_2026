package com.contructor;

public class Rectangle {

	int length, width;

	public Rectangle(int l, int w) {
		length = l;
		width = w;

	}

	public Rectangle(int side) {
		length = width = side;
	}

	public int area() {
		return length * width;
	}

	public Rectangle() {
		System.out.println("Default constructor");
	}

	public static void main(String args[]) {

		Rectangle rect1 = new Rectangle();
		Rectangle r1 = new Rectangle(10, 15);
		Rectangle r2 = new Rectangle(7);
		System.out.println(r1.area());
		System.out.println(r2.area());
	}

}
