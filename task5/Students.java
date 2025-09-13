package task5;

import java.util.Arrays;
import java.util.List;

public class Students {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> str=Arrays.asList("Abi","Priya","Venkat","Ajay","Surya","Magilini","Aravindh","Praveen","Arthi","Anitha");//give 10 students name
		List<String> filtered = str.stream().filter(s -> s.startsWith("A")).toList();//Filter the students startWith "A"
		System.out.println("Filtered="+filtered);

	}

}
