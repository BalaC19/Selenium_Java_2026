package strtjava;

import java.util.Scanner;

public class PatternDemo {
public static void main(String[] args) {
		
		int rows = 5;
		for ( int i = 1; i <= rows; i++) 
		{
			for ( int j = 1; j <= i; j++)
			{
				System.out.print("* ");
			}
		System.out.println( );
		}
	


 //System.out.println("******************************");
 
 	int row = 6;
 	
 	for ( int i =row; i>=1;i-- ) {
 		for (int j=1 ; j<=i; j++) {
 			System.out.print("* ");
 		}
 		System.out.println( );
 	
 	}
 }
}
 	




