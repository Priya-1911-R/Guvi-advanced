package java17feature.IOexp;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExp {
	
	public static void main(String args[]) throws IOException {
		FileWriter fw = null;
		try {
			
			fw = new FileWriter("Output.txt");
			fw.write("Hi Welcome..........");
			System.out.println("Execution completed");
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			fw.close();
		}
	}

}
