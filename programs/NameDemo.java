package programs;

public class NameDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C a =new C();
		D b=new D();
		System.out.println("Default Name of thread A is"+a.getName());
		System.out.println("Default Name of thread B is"+b.getName());
		
		a.setName("Kamal");
		b.setName("Selva");
		
		System.out.println("New name of Thread A is "+a.getName());
		System.out.println("New Name of Thread B  is "+b.getName());
		
		a.start();
		b.start();

	}

}
class C extends Thread{
	public void run() {
		System.out.println("Thread A is running...");
	}
}
class D extends Thread{
	public void run() {
		System.out.println("Thread b is running...");
	}
}