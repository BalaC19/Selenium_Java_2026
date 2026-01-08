package strtjava;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner number = new Scanner (System.in);
		System.out.println("Enter a number:");
		int num = number.nextInt();
		
		if (num % 2 == 0)
		{
			System.out.println("even number");
			
		}
		else
		{
			System.out.println("odd number");
		}
		
	}

}
