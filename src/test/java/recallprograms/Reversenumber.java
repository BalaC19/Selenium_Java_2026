package recallprograms;

import java.util.Scanner;

public class Reversenumber
{

	public static void main(String[] args)
	{
		
		Scanner input = new Scanner(System.in);
		System.out.println(" Enter a value: ");
		String value = input.nextLine();
		
		String reverse = " ";
		
		for ( int i = value.length()-1; i>=0; i--)
		{
			reverse += value.charAt(i);
		}
		
		System.out.println("String reverse:"+ reverse);
		
	}

}
