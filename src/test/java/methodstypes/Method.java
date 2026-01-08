package methodstypes;

public class Method {
	
	String a = "name";  // variable instance /class
	
	public Method() {
		
		String a = this.a;  // variable initialization

	}
	
	public void Method1() {
		String s1 = "hello";
		String s = new String("hello");
		System.out.println(s1);
		System.out.println(s);
		System.out.println(a);

	}


	public static void main(String[] args) {
		
		Method m = new Method();
		m.Method1();
		
	}
}
