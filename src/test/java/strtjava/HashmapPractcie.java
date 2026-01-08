package strtjava;

import java.util.HashMap;
import java.util.Map;

public class HashmapPractcie {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap <Integer, String> mymap = new HashMap<Integer, String>();
		
		mymap.put(123, "Ram");
		mymap.put(150, "Krishna");
		mymap.put(120, "Bala");
		mymap.put(null, "null");
		
		
		System.out.println(mymap);
		
		
		for (Map.Entry<Integer,String> e:mymap.entrySet()) {
			System.out.println("key="+ e.getKey()+ "," + "Value="+ e.getValue());
			
		}	
	}

}
