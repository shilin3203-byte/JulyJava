package arraytask.pkg;

import java.util.Scanner;

public class MaximumAndMinimum {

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
		int max=arr[0];
		int min=arr[0];
		for(int i=0;i<size;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("Maximum Value = " + max);
        System.out.println("Minimum Value = " + min);
	}

}
