package java8Feature.DateTimeAPI;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;

public class DateTimeExample {
	
	public static void main(String args[]) {
		
		Date d = new Date();
		System.out.println(d.getDate());
		
		LocalDate date = LocalDate.now();
		System.out.println("date = "+date);
		
		Integer year = 2005;
		Integer month = 10;
		Integer dd = 12;
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MMM/yyyy hh:mm");
		LocalDate d1 = LocalDate.of(2025, 10, 14);
		LocalTime t = LocalTime.of(12, 05);
		
		LocalDateTime dt = LocalDateTime.of(d1, t);
		String formatedDate = dt.format(format);
		System.out.println("formatedDate = "+formatedDate);
		
		DateTimeFormatter format1 = DateTimeFormatter.ofPattern("MMM/dd/yyyy");
		String formatedDate1 = d1.format(format1);
		System.out.println("formatedDate1 = "+formatedDate1);
		
		Period p = Period.between(date, d1);
		System.out.println(p.getDays());
		System.out.println(p.getMonths());
		System.out.println(p.getYears());
		
	}

}