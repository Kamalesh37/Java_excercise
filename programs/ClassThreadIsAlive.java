package programs;
import java.util.*;

public class ClassThreadIsAlive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThread t1=new MyThread();
		MyThread t2=new MyThread();
		System.out.println(t1.isAlive());
		System.out.println(t2.isAlive());
		
		t1.start();
		t2.start();

	}

}
class MyThread extends Thread{
	public void run() {
		System.out.println("r1");
		try {
			Thread.sleep(500);
		}
		catch(InterruptedException e) {
			System.out.println(e);
		}
		System.out.println("r2");
	}
}
