package JavaProgramPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OcurrenceProgram {

	public static void main(String[] args) {

		String s = "Bala Krishna";

		for (char ch = 'a'; ch <= 'z'; ch++) {
			int count = 0;

			for (int i = 0; i < s.length(); i++) {
				if (s.charAt(i) == ch)
					count++;
			}
			if (count > 0)
				System.out.println(ch + " occurres " + count + " times");

		}

	}

}
