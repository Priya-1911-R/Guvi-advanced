package java17feature.IOexp;

import java.io.BufferedReader;
import java.io.FileReader;

public class FileReaderExp {
	
	public static void main(String args[]) {
		
		//try with resource
		try(BufferedReader br = new BufferedReader(new FileReader("Output.txt"))) {
			
			String line;
			
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}