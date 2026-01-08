package strtjava;

import java.util.Scanner;

public class Sumofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("Input Ingeter btw 0 and 1000: ");
		int num = input.nextInt();
		
		int firstDigit = num % 10;
		int remainingNumber = num /10;
		int secondDigit = num % 10;
		remainingNumber = num /10;
		int thirdDigit = num %10;
		remainingNumber = num /10;
		int fourthDigit = num % 10;
		remainingNumber = num /10;
		
	//	int sum = thirdDigit + firstDigit + secondDigit ;
		
		int sum = firstDigit + secondDigit + thirdDigit;
		
		System.out.println("sum of all digits in" + num + " is " + sum);

		// to caluclate area of square
		int c = 20;
		
		int a = c * c ;
		
		System.out.println("area of square:"+ a);
		
		// caluclate certain persentage of number
		
		int b = 2453;
		
		int d = b % 100;
		
		System.out.println("Percent of number:"+ d);
		
		
	}

}
