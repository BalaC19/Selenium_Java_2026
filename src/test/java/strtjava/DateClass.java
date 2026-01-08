package strtjava;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateClass {

	public static void main(String[] args) {
		
		Date d = new Date(); // fetch date 
		
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		SimpleDateFormat sd = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss");
		System.out.println(sdf.format(d)); // prints date in specifed format
		System.out.println(sd.format(d));
		System.out.println(d.toString());  // prints date

	}

}
