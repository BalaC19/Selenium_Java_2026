package strtjava;

import java.util.HashMap;
import java.util.Scanner;

public class CharOccurenceHashmap {

	public static void main(String[] args) {
	
		Scanner input = new Scanner (System.in);
		System.out.println("Enter a String:");
		String	str = input.next();
		
		HashMap<Character,Integer> charCount = new HashMap<>(); 
		
		for (char ch: str.toCharArray())
		{
			if(charCount.containsKey(ch)) {
				charCount.put(ch, charCount.get(ch)+1);
				}
				else {
					charCount.put(ch, 1);
					
				}
			}
		System.out.println(charCount);
		}
	
	}


