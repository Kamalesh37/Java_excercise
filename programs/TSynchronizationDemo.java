package programs;

class PrinTable{
	public synchronized void printable(int n) {
		System.out.println("Table of"+n);
		for(int i=1;i<=10;i++) {
			System.out.println(n*i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
class MyThread_1 extends Thread{
	PrinTable pt;
	MyThread_1(PrinTable pt){
		this.pt=pt;
	}
	public void run() {
		pt.printable(2);
	}
}
class MyThread_2 extends Thread{
	PrinTable pt;
	MyThread_2(PrinTable pt){
		this.pt=pt;
	}
	public void run() {
		pt.printable(5);
	}
}
public class TSynchronizationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrinTable obj=new PrinTable();
		MyThread_1 t1=new MyThread_1(obj);
		MyThread_2 t2=new MyThread_2(obj);
		
		t1.start();
		t2.start();

	}

}
