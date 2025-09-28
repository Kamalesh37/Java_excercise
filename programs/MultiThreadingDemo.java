package programs;

public class MultiThreadingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tortoise t=new Tortoise();
		Hare h=new Hare();
		t.start();
		h.start();

	}

}
class Tortoise extends Thread{
	public void run() {
		for(int i=1;i<=101;i++) {
			System.out.println("distancse travelled by tortoise="+i);
		}
		System.out.println("tortoise has completed the race...");
	}
}

class Hare extends Thread{
	public void run() {
		for(int j=1;j<=101;j++) {
			System.out.println("Distance travelled by hare="+j);
		}
		System.out.println("Hare has completed the Race...");
	}
}
