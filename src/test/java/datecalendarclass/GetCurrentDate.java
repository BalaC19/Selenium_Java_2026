package datecalendarclass;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class GetCurrentDate {

	public static void main(String[] args) {
		
		Calendar calender = Calendar.getInstance();
		calender.add(Calendar.MONTH,0);
		calender.add(Calendar.YEAR,0);
		calender.add(Calendar.DATE,0);
		Date currentdate = calender.getTime();
		SimpleDateFormat formatter1 = new SimpleDateFormat("dd-MMM-yyyy");
		String strDate1 = formatter1.format(currentdate);
		System.out.println(strDate1);
	}

}
