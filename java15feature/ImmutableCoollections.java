package java15feature;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableCoollections {
		
	public static void main(String args[]) {
			List<String> list = new ArrayList();
			list.add("Java");
			list.add("C");
			list.add("C++");
			System.out.println("List = "+list);
			
			List<String> immutableList = Collections.unmodifiableList(list);
			System.out.println("immutableList = "+immutableList);
//			immutableList.add("Python");
			
		

	}


}
