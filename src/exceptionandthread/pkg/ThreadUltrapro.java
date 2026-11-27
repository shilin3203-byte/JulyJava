package exceptionandthread.pkg;
class ThreadDemo extends Thread{
	public void run() {
		for(int i=1;i<=5;i++)
		{
			System.out.println("Demo Thread");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class ThreadUltrapro {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ThreadDemo ob=new ThreadDemo();
		ob.start(); //to call thread run class using start() method
		for(int i=1;i<=5;i++)
		{
			System.out.println("Main Thread");
			Thread.sleep(1000);
		}

	}

}
