package strtjava;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;

import net.bytebuddy.implementation.bytecode.collection.ArrayLength;

public class Reverse_Stringusingsplit {

	public static void main(String[] args) {
	
		
	Scanner scanner = new Scanner(System.in);
	System.out.println("Enter a string to reverse:");
	String input = scanner.nextLine();
	String[] words = input.split(" ");
	StringBuilder reversedString = new StringBuilder();

	for (String word : words) {
		reversedString.append(new StringBuilder(word).reverse().toString()).append("");
 }
	
		System.out.println("The reverse String is:"+ 
				reversedString.toString().trim());
	scanner.close();

	
	}
}	

