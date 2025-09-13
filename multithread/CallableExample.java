package multithread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample{

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			
		ExecutorService executor=Executors.newFixedThreadPool(2);
		Runnable Task1=() -> System.out.println("Running Task1");
		
		Callable<Integer> task2=() ->{
			return 134;
		};
		executor.execute(Task1);
		Future<Integer> result=executor.submit(task2);
		
			System.out.println("result="+result.get());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
