package java8Feature;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CompletableFuture<String> future=CompletableFuture.supplyAsync(()->{try{
			Thread.sleep(1000);
			System.out.println("12324253");
		}catch(InterruptedException e) {}
			return  "hii...completablefuture ";
				
	});
	System.out.println("");
	future.thenAccept(System.out::println);
	}

}
