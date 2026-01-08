package strtjava;

import java.util.Scanner;

public class Differentapproachsum_ofDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner (System.in);
		System.out.println("Enter a number:");
		int number  = input.nextInt();
		
		int sum = 0;
		
		while (number!=0) 
		{
			sum+= number % 10;
			number /= 10;
		}
	
		System.out.println("sum of digits:" + sum);
		int year = 2025;
		boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
		System.out.println(isLeap);
		
		
		boolean isLeapyear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
		
	}

}

 
