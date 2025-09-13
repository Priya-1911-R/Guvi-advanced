package java8Feature.methodrefrence;

public class InstanceMethodRef {
	
	public void instanceRefPrint(String msg) {
		System.out.println("message="+msg);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InstanceMethodRef obj=new InstanceMethodRef();
		obj.instanceRefPrint("Hii Welcome");
		
		FunctionInterface f=obj::instanceRefPrint;
		
		FunctionInterface1 f1=String::concat;
		
		String result=f1.concatString("hii","welcome");
		System.out.println("result="+result);
		
		f.displayMsg("hiiii ");
		System.out.println("Result="+result);
		
	}

}
