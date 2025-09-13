package task5;

import java.util.Arrays;
import java.util.List;

public class ListEmpty {

	public static void main(String[] args) {
		
		List<String> liststrings=Arrays.asList("abc","","bc","efg","abcd","","jkl");
		
		
		boolean listEmpty = liststrings.stream().allMatch(String::isEmpty);//check list is empty or not
	    System.out.println("List is empty? " + listEmpty);
	        
		System.out.println("Non-empty values:");
	    liststrings.stream().filter(s -> !s.isEmpty()) .forEach(e ->System.out.println(e));//print the non-empty values
	
	}
	
	
}
