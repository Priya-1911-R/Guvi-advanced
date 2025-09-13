package java9feature.privatemethod;

public interface Animal {

//	public void walk();
	
	public void milk();

	public void sleep();
	
	public default void eat() {
		System.out.println(add(10, 5));
		System.out.println("Hiiii");
	}
	
	public static void sound() {
		System.out.println(add(10, 5));
		System.out.println("sound....");
	}
	
	private static Integer add(int i, int j) {
		return i+j;
	}

}