package javaBasic;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date date = new Date(); //declare date
		System.out.println(date); 
		System.out.println(date.toString());
		SimpleDateFormat ft = new SimpleDateFormat("E dd.yyyy.MM 'at' hh:ss:mm a zzz");
		System.out.println(ft.format(date));
	}

}
