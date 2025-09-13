package test;

import java.util.Arrays;
import java.util.List;

public class Filter {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> str=Arrays.asList("Priya","Venkat","Sunty","Magilini","Praveen","Preethi");
		List<String> filtered = str.stream().filter(s -> s.startsWith("Pr")).toList();
		System.out.println("Filtered="+filtered);

	}

}
