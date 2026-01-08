package javaQuestioninterviewperpective;

import java.util.Scanner;

public class FactorialRecurrison {

	public static void main (String args[]){
		
		Scanner input = new Scanner (System.in);
		System.out.println("Enter a number:");
		int num = input.nextInt();
		
		int result = factorial(num);
		System.out.println("Factorial of " + num + " is: " + result);
		
	}
	public static int factorial(int n)
	{
		if (n == 0) {
			return 1;
		}
		else {
			return n * factorial (n-1); 
		}
	}
}
