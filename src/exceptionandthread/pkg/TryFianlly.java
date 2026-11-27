package exceptionandthread.pkg;

public class TryFianlly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4};
		int a[]=null;
		System.out.println(arr[3]);
		try {
		System.out.println(10/0);
		System.out.println(a[1]);
		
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
