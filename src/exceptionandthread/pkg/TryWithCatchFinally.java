package exceptionandthread.pkg;

public class TryWithCatchFinally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4};
		int a[]=null;
		System.out.println(arr[3]);
		try {
		System.out.println(10/0);
		System.out.println(a[1]);
		System.out.println(arr[4]);
		
		}
		catch(ArrayIndexOutOfBoundsException e1) {
			System.out.println(e1);
		}
		catch(NullPointerException e2) {
			System.out.println(e2);
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally {
			System.out.println(arr[2]);
			
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		

	}

}
