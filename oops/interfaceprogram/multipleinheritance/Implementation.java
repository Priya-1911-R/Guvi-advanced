package oops.interfaceprogram.multipleinheritance;

public class Implementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Birds b=new Bat();
		Animal a=new Bat();
		
		b.fly();
		b.Sleep();
		a.Sleep();
		a.Walk();
		a.eat();
	}

}
