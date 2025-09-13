package java8Feature.methodrefrence;

import java.util.Arrays;

public class StaticMethodExp {

	
	public static void print(String s) {
		System.out.println("s="+s);
	}
	public static void main(String[] args) {
		
		String[] name= {"raj","mani","venkat","priya"};
		
		print("Hiii");
		

		FunctionInterface f=StaticMethodExp::print;
		
		f.displayMsg("133434");
		
		//Arrays.stream(name).forEach(StaticMethodExp::print);
		
	}

}

interface FunctionInterface{
	
	
	
	
	
	
	void displayMsg(String a);
	
	
}
