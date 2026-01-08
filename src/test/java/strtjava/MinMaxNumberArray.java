package strtjava;

public class MinMaxNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = {12,23,45,34,56,234,34,21,23};
		
		int min = numbers[0];
		int max = numbers[0];
		
		
		for ( int i = 1; i < numbers.length; i++)
		{
			if (numbers[i] < min)
			{
				min = numbers[i];
			}
			if (numbers[i] > max)
			{
				max = numbers[i];
			}
		}
		
		System.out.println("Smallest number:" + min);
		System.out.println("Largest number:"  + max);
		
	}

}
