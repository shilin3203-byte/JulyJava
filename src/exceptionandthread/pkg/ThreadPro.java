package exceptionandthread.pkg;

public class ThreadPro {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
		Thread t=Thread.currentThread();
		System.out.println("Current Thread: "+t);
		
		t.setName("MyThread");
		System.out.println("New Thread : "+(t.getName()));
		System.out.println(t);
		
		for(int i=1;i<=5;i++)
		{
			System.out.println(i);
			Thread.sleep(2000);
		}

	}

}
