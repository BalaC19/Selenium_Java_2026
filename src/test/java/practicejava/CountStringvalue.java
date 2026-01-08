package practicejava;

import java.util.Scanner;

public class CountStringvalue {

	public static void main(String[] args) {
		
		// using scanner class
		System.out.println("Enter a String:");
		Scanner input = new Scanner (System.in);
		String value = input.next();
		String reversed = "";
		
		
		
		for (int i= value.length()-1; i>=0;i--)
		{
			reversed  = reversed+ value.charAt(i);
		}
		System.out.println(reversed);
	}

}
