package programs;
import java.util.*;

public class Interface_java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b=new B();
		Thread t=new Thread(b);
		t.start();

	}

}
class B implements Runnable{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Thread A value="+i);
		}
	}
}
