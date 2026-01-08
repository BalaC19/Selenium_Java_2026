package strtjava;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArraylistDemo {

	public static void main(String[] args) {
		
		// delcaration 
		ArrayList mylist = new ArrayList();  // used for store heterogenious data
		
	//	 List mylist = new ArrayList();
		
	//	ArrayList <String>mylist = new ArrayList<String>(); for homogenious

		// adding data into aaraylist
		
		mylist.add(100);
		mylist.add(1234);
		mylist.add("snou");
		mylist.add('A');
		mylist.add(100);
		
		// size of arraylist
		
		System.out.println("size:"+ mylist.size());
		System.out.println("print arraylist:"+ mylist);
		
		mylist.add(2, "java");
		
		// modify or replace or change
		mylist.set(2,"Python");
		
		// retrive specific element
		
		System.out.println(mylist.get(2));
		System.out.println("print arraylist after adding:"+ mylist);
		
		for(int i=0; i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		
		for (Object X: mylist) {
			System.out.println(X);
		}
		
		// using iterator
		
		Iterator it = mylist.iterator();
		
		while (it.hasNext())
		{
			System.out.println(it.next());
		}
		
		System.out.println(mylist.isEmpty());
		mylist.remove(4);
	//	System.out.println("print arraylist afterrmove:"+ mylist);
		
		ArrayList mylist2 = new ArrayList();
		mylist2.add(1234);
		mylist2.add('A');
		
		
		//mylist.
		mylist.removeAll(mylist2);
		System.out.println("after removing elements:"+ mylist);
		
		
		
		
		
		
	}

}
