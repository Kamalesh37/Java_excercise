package programs;

public class Priority {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
		Thread3 t3=new Thread3();
		System.out.println("Default Priority for Thread1 is:"+t1.getPriority());
		System.out.println("Default Priority for Thread2 is:"+t2.getPriority());
		System.out.println("Default Priority for Thread3 is:"+t3.getPriority());
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.NORM_PRIORITY);
		t3.setPriority(Thread.MAX_PRIORITY);
		System.out.println("New priority of Thread1 is:"+t1.getPriority());
		System.out.println("New priority of Thread2 is:"+t2.getPriority());
		System.out.println("New priority of Thread3 is:"+t3.getPriority());
		
		t1.start();
		t2.start();
		t3.start();

	}

}
class Thread1 extends Thread{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Thread1 i="+i);
		}
		System.out.println("Thread1 is in terminated state");
	}
}
class Thread2 extends Thread{
	public void run() {
		for(int j=1;j<=5;j++) {
			System.out.println("Thread 2 j="+j);
		}
		System.out.println("Thread 2 is in terminated state");
	}
}
class Thread3 extends Thread{
	public void run() {
		for(int k=1;k<=5;k++) {
			System.out.println("Thread3 k="+k);
		}
		System.out.println("Thread3 is in Terminated State");
	}
}