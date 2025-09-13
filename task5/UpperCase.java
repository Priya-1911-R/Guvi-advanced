package task5;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UpperCase {
	//main method
	public static void main(String[] args) {
		
		Stream<String> names=Stream.of("aBc","d","ef");
		
		List<String> result=names.map(String::toUpperCase).collect(Collectors.toList());//convert to uppercase
		System.out.println("result="+result);
	}

}
