package java9feature.privatemethod;

public class Bat implements Animal, Birds {

	@Override
	public void fly() {
		System.out.println("Flying.....");
	}

	@Override
	public void milk() {
		System.out.println("giving milk....");
	}

	@Override
	public void sleep() {
		System.out.println("sleeping...........");
	}
	
}