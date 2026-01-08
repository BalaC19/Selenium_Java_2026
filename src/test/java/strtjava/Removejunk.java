package strtjava;

import java.util.Scanner;

public class Removejunk {

	public static void main(String[] args) {
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter a Junk:");
		
		String a = input.next();
		
		a = a.replaceAll("[^a-zA-Z0-9]", "");

		System.out.println(a);
	}

}
