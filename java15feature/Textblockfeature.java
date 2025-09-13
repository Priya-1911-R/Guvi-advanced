package java15feature;

public class Textblockfeature {
	
	

	
		public static void main(String args[]) {
			
			String text = "{\n"
								+ "\"name\": \"priya\", \n"
								+ "\"age\": 22\n"
								+ "}";
			System.out.println("text = "+text);
			
			System.out.println("-------------------------------");
			String txt = """
							{
								"name": "venkat",
								"age": 22
							}
					""";
			System.out.println("txt = "+txt);
		

	}


}
