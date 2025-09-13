package java8Feature.methodrefrence;

public interface FunctionInterface1 {
	
	String concatString(String s,String x);
	
	default void print(){
		System.out.println("");
	}

	public static void display() {
		System.out.println("");
		}
	

}
