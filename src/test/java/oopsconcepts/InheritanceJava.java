package oopsconcepts;


class A
{

	int a;
	void display()
	{
		System.out.println(a);
	}
	
}

class B extends A
{
	int b;
	void show()
	{
		System.out.println(b);
	}
}

class C extends B
{
	int c;
	void print()
	{
		System.out.println(c);
	}
}

class D extends C {
	int d;

	void read() {

		System.out.println(d);
	}
}

public class InheritanceJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		C objb = new C();
		
		objb.a = 10;
		objb.b = 20;
		objb.c = 30;
		
		
		objb.display();
		objb.show();
		objb.print();
		
		
	}

}
