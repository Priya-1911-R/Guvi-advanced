package java17feature.recordExp;

public class GarbageCollectorExp {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Method Running......");
	}
	
	public static void main(String args[]) {
		System.out.println("Exceution Started");
		GarbageCollectorExp emp = new GarbageCollectorExp();
		emp = null;
		GarbageCollectorExp emp1 = new GarbageCollectorExp();
		
//		System.gc();
		Runtime.getRuntime().gc();
		
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Exceution Completed");
	}

}