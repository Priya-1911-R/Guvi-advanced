package oops.interfaceprogram.multipleinheritance;

public class Bat implements Animal,Birds {

	@Override
	public void fly() {
		// TODO Auto-generated method stub
		System.out.println("Flying....");
	}

	@Override
	public void Walk() {
		// TODO Auto-generated method stub
		System.out.println("Walking....");
	}

	@Override
	public void Sleep() {
		// TODO Auto-generated method stub
		System.out.println("Sleeping....");
	}

}
