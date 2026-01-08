package strtjava;

import java.util.Scanner;

public class ReverseString {

	public static void main(String args[]) {
		// TODO Auto-generated method stub

		Scanner value = new Scanner (System.in);
		System.out.println("Enter a value:");
		String input = value.next();
		String reversed = "";
		
		for (int i = input.length()-1; i>=0; i--) 
		{
			reversed += input.charAt(i);
			
		}
		
		System.out.println("Reversed String:"+ reversed);
	
		if(input.equals(reversed))
		{
			System.out.println("Palindrome");
		}
		else 
		{
			System.out.println("not palaindrome");
		}
	
     }
}

