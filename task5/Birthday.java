package task5;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Birthday {
	
	    public static void main(String[] args) {
	    	
	        Scanner scanner = new Scanner(System.in);
	    	
	        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");	 // Define the format
	        
	        System.out.print("Enter your birthdate (yyyy-mm-dd): ");// give a input
	        String input = scanner.nextLine();
	        
	        LocalDate birthDate = LocalDate.parse(input,format);//give a birthDate
	        
	        LocalDate today = LocalDate.now();//current day
	        
	        Period age = Period.between(birthDate, today);
	       // System.out.println(age.getDays());
	        System.out.println("Your age is: " + age.getYears() + " years, " 
	                           + age.getMonths() + " months, and " 
	                           + age.getDays() + " days.");
	        //Period age = Period.between(birthDate, today);
	        
	    }
	}



