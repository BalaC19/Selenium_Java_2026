package javaimpconcepts;

public class CallbyReference {

	public static void main(String[] args) {
		
		
		Test1 test1 = new Test1();
		test1.number = 100;
		
		System.out.println("value beofore method"+ test1.number);
		
		test1.m2(test1);
		
		System.out.println("value of method:"+ test1.number);
		

	}

}
// call by reference will change the reference value/ object