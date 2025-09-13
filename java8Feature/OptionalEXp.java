package java8Feature;

import java.util.Optional;

public class OptionalEXp
 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Optional<String> name=Optional.of("Priya");
		
		System.out.println(name.get());
		System.out.println(name.isPresent());
		
		String name1="Venkat";
		if(name1!=null) {
			System.out.println(name1.toUpperCase());
		}
		/*Optional
		.ofNullable(name1).map(String::toUpperCase).ifPresentorElse("name is null");*/
		Optional
			.ofNullable(name1).map(String::toUpperCase).ifPresent(System.out::println);
		
		String city="Madurai";
		Optional<String> optionalcity=Optional.ofNullable(city);
		Optional <String> emptyOptional=Optional.empty();
		System.out.println("Optionalcity="+optionalcity);
		System.out.println("emptyOptional="+emptyOptional);
		if(optionalcity.isPresent()) {
			System.out.println("city="+optionalcity.get());
			
		}else {
			System.out.println("city not present");
			
		}
		String defaultcity=optionalcity.orElse("Chennai");
		System.out.println("defaultcity="+defaultcity);
		
		String requiredcity=optionalcity.orElseThrow(()->new IllegalArgumentException("city is empty"));
		System.out.println("requiredcity="+requiredcity);
		
		
		
		
	}

}
