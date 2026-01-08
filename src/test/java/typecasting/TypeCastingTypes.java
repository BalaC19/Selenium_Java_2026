package typecasting;

public class TypeCastingTypes {

	public static void main(String[] args) {
		
		int intvalue = 120;
		long longvalue = intvalue;
		System.out.println(longvalue);  // upcasting
		
		float fvalue = 0.12f;
		double dvalue = fvalue;
		System.out.println(dvalue);  // upcasting
		
		long lvalue = 100000;
		int ivalue = (int) lvalue;
		System.out.println(ivalue);
		
		
		
		
		

	}

}
