package javaimpconcepts;

public class Methodoverloading {

	
	int a =12, b=15;
	void add() {
		
		System.out.println(a+b);
	}
	
	void add(int a, int b) {
		System.out.println(a+b);
	}
	
	void add(int a, double b) {
		System.out.println(a+b);
	}
	
	void add(double a, int b) {
		System.out.println(a+b);
	}

	
	public static void main(String[] args) {
		
		Methodoverloading a = new Methodoverloading();
		a.add();
		a.add(10.5,10);
		a.add(1045,203);
		a.add(10, 0.123);
		
	}
	
}


// constructor overall loading also same as method over loading, but constructor is used to initialize variables only,
// THIS Keyword is only used in constructor to call local variable.