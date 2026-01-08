package strtjava;

import java.util.*;

public class Hashmap {

	public static void main(String[] args) {
		
	HashMap<String, Integer> map = new HashMap<String, Integer>();
	
	// insertion
	
	map.put("India", 120);
	map.put("US", 180);
	map.put("France", 130);
	map.put("china", 100);
	System.out.println(map);
	
	
	
	map.put("India", 150);
	System.out.println(map.entrySet());
	System.out.println(map.containsKey("India"));
	System.out.println(map.get("India"));
	
	System.out.println(map.get("Indoesia"));
	System.out.println("after update:"+map);
	
	
	int arr[] = {12,32,34,345,23};
	
	// normal for loop
	for (int i=0; i<arr.length;i++) {
		System.out.println(arr[i]+" ");
		
	}
	
	// enchanced for loop
	for(int val: arr) {
		System.out.println(val+" ");
	}
	
	//hashmap iteration
	
    for (Map.Entry<String, Integer >e: map.entrySet()) {
    	System.out.println("Key="+e.getKey()+ ","+ "Value="+e.getValue());
    //	System.out.println("Value="+e.getValue());
    }
	
    
    Set<String> keys = map.keySet();
    
    for (String key: keys) {
    	System.out.println(key+" "+ map.get(key));
    }
	
	
	}
	

}
