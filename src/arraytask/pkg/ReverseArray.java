package arraytask.pkg;

import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size=scan.nextInt();
		System.out.println("Enter the array elements:");
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
			 arr[i]=scan.nextInt();
		}
		for(int i=0;i<size;i++) {
			System.out.println(arr[i]);
		}
		//Reverse
		System.out.println();
		for(int i=(size-1);i>=0;i--) {
			System.out.println(arr[i]);
		}
		

	}

}
