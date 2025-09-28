package programs;

public class JoinDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Thread_1 t1=new Thread_1();
		Thread_2 t2=new Thread_2();
		t1.start();
		try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		t2.start();
	}

}
class Thread_1 extends Thread{
	public void run() {
		for(int i=1;i<=5;i++) {
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Thread1 value is :"+i);
		}
	}
}
class Thread_2 extends Thread{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Thread2 value is :"+i);
		}
	}
}
