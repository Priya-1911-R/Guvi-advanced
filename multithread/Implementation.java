package multithread;

public class Implementation{
	public static void main(String args[]) {
		Table t=new Table();
		MyTable1 t1=new MyTable1(t);
		MyTable2 t2=new MyTable2(t);
		
		t1.start();
		t2.start();
	}
}

 class MyTable1 extends Thread {
	
	Table t;
	MyTable1(Table table){
		this.t=table;
	}
	@Override
	public void run() {
		t.printTable(5);
	}
	

}
class Table extends Thread{
	public void printTable(int n) {
		synchronized (this) {
			for(int i=1;i<=5;i++) {
				try {
					System.out.println(n+"*"+i+"="+(n*i));
					Thread.sleep(500);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
class MyTable2 extends Thread{
	Table t;
	MyTable2(Table table){
		this.t=table;
	}
	@Override
	public void run() {
		t.printTable(7
				);
	}
	
	
}
