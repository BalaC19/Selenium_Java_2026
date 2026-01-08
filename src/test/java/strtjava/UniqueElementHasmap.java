package strtjava;

import java.util.HashMap;

public class UniqueElementHasmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1,23,23,2,2,2,34,23,5};
		
		HashMap<Integer, Boolean> uniqueElement = new HashMap<>();
		
		for (int element: arr)
		{
			uniqueElement.put(element, true);
		}
		
		System.out.println("Unique Elements:");
		
		for(Integer Key: uniqueElement.keySet()) {
			System.out.println(Key+" ");
		}
		
		
	}

}
