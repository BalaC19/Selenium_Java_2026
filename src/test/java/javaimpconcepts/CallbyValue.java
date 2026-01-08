package javaimpconcepts;

public class CallbyValue {
	public static void main(String[]args) {
		
		
		Test t = new Test();
		
		int number = 100;
		
		System.out.println("Before number method: "+number);
		
		t.m1(number);
		
		System.out.println("after number method: "+number);
		
	}

}
