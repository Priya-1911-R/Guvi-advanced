package oops.interfaceprogram.multipleinheritance;

public interface Animal {
	public void Walk();
	
	public void Sleep();
	
	public default void eat() {
		System.out.println("eat");
	}
}
