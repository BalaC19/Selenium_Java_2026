package strtjava;

public class Stringcomparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s1 = "Welcome";
		String s2 = "  WelCome    ";
		
		String s3 = new String("Welcome");
		String s4 = s3;
		System.out.println(s1.equals(s2));
		
		System.out.println(s1==s2);
		
		System.out.println(s3==s4);

		
		System.out.println(s1.length());
		
		System.out.println(s1.concat(s2));
		System.out.println(s1.charAt(2));
		
		System.out.println(s1.contains("Welcome"));
		
		System.out.println(s1.equalsIgnoreCase(s2));

		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		System.out.println(s1.trim());
		
	//	System.out.println(s1.split(s2));
		
		

		
	}

}
