package arraystring.pkg;

import java.util.Scanner;

public class ScannerclassArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 		Scanner scan=new Scanner(System.in);
		 		
				System.out.println("Enter the array size:");
				int size=scan.nextInt();
				
				//declaration
				int arr[]=new int[size];
				System.out.println("Enter the array elements:");
				for(int i=0;i<arr.length;i++)
				{
					arr[i]=scan.nextInt();
				}
				
				System.out.println("Array elements are :");
				for(int i=0;i<arr.length;i++)
				{
					System.out.println(arr[i]);
				}
				

	}

}
