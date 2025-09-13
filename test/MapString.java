package test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class MapString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> str=Arrays.asList("Priya","Venkat","Sunty","Magilini","Praveen","Preethi");
		Map<String,Integer> n= str.stream().collect(Collectors.toMap(name->name,name->name.length()));
		System.out.println(n);
	}

}
