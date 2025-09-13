package java8Feature;

public class LambdaExpressionExp {

	public static void main(String[] args) {
		// anonymous
		FunctionalInterfaceExp f=new FunctionalInterfaceExp() {
		
		@Override
		public void print() {
			System.out.println("printing message...");
		}
		
		};
		f.print();
		//lambda expression
		
		FunctionalInterfaceExp f1=()->System.out.println("message printing...");
		
		f1.print();
		
		 ParameterFunctional p=(i,j) -> i+j;
		 int result=p.add(10, 13);
		 System.out.println("result="+result);
		 
		 
	}

}
