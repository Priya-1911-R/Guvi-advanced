package java8Feature.methodrefrence;

public class ConstructorRef {
	
	ConstructorRef(String s){
		System.out.println("s="+s);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FunctionInterface f=ConstructorRef::new;
		f.displayMsg("hii");
	}

}
