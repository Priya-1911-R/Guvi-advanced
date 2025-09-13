package java8Feature.defaultstatic;

public interface Animal {

//	public void walk();
	
	public void milk();

	public void sleep();
	
	public default void eat() {
		System.out.println("Hiiii");
	}
	
	public static void sound() {
		System.out.println("sound....");
	}
}