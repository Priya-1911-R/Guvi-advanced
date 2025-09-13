package multithread;

public class RunnableExample implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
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
	public static void main (String args[]) {
		
		ThreadGroup tg=new ThreadGroup("Threadgroup");
		RunnableExample r=new RunnableExample();
		Thread t1=new Thread(tg,new RunnableExample(),"Thread-1");
		Thread t2=new Thread(tg,new RunnableExample(),"Thread-2");
		t1.start();
		t2.start();
		
		System.out.println("TG name"+tg.getName());
		tg.list();
	}
		
}
	


