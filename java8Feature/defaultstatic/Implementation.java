package java8Feature.defaultstatic;

public class Implementation {

	public static void main(String args[]) {
		
		Animal a = new Bat();
		
		Birds b = new Bat();
		
		a.milk();
		a.sleep();
		
		
		b.fly();
		b.sleep();
		b.milk();
		
		a.eat();
		
		Animal.sound();
		
	}
	
}