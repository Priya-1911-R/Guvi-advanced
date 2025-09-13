package multithread;

public class SyncronizedExample extends Thread {
	
	@Override
	public synchronized void run() {
		printValue();
	}

	private  void printValue() {
		// TODO Auto-generated method stub
		try {
			for(int i=0;i<=5;i++) {
			System.out.println("Thread running..."+Thread.currentThread().getName());
				//Thread.sleep(1000);
			}
		} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
			}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SyncronizedExample t1=new SyncronizedExample();
		SyncronizedExample t2=new SyncronizedExample();
		t1.setName("Thread-1");
		t2.setName("Thread-2");
		t1.start();
		t2.start();
	}

}
