package programs;
import java.util.*;
public class Multithreading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a=new A();
		a.start();

	}

}
class A extends Thread{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Thread A value ="+i);
		}
	}
}
