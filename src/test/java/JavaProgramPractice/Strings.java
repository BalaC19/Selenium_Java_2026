package JavaProgramPractice;

import java.util.Scanner;

public class Strings {

	public static void main(String[] args) {
		
		// reverse string
		
		System.out.println("Enter String:");
		Scanner input = new Scanner (System.in);
		String b = input.next();
		String reverse = " ";
		
		for (int i = b.length()-1; i>=0;i--)
		{
			reverse += b.charAt(i);
		}
		
			
		
		System.out.println("Reverse String =" + reverse);
		

		
	}

}
