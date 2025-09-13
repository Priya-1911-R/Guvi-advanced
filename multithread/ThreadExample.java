package multithread;

public class ThreadExample extends Thread {
	@Override
	public void run() {
	try {
		for(int i=0;i<=5;i++) {
		System.out.println("Thread running..."+Thread.currentThread().getName()+"-"+Thread.currentThread().getPriority());
			Thread.sleep(1000);
		}
	} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
		}
	}
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThreadExample t1=new ThreadExample();
		ThreadExample t2=new ThreadExample();
		//t1.run();
		t2.setPriority(MIN_PRIORITY);
		t1.setPriority(MAX_PRIORITY);
		t1.setDaemon(false);
		t1.setName("Thread 1");
		t2.setName("Thread 2");
		t1.start();
		t2.start();
		
		
		
	}
}
