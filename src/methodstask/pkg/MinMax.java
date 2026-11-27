package methodstask.pkg;

import java.util.Scanner;

public class MinMax {
	public void min(int a,int b, int c) {
		if(b>a&&c>a) {
			System.out.println("Minimum="+a);
		}
		else if(a>b&&c>b) {
			System.out.println("Minimum="+b);
		}
		else {
			System.out.println("Minimum="+c);
		}
		
	}
public void max(int a,int b, int c) {
	if(a>b&&a>b) {
		System.out.println("Maximum="+a);
	}
	else if(b>a&&b>c) {
		System.out.println("Maximum="+b);
	}
	else {
		System.out.println("Maximum="+c);
	}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the 3 numbers:");
		
		int a=scan.nextInt();
		int b=scan.nextInt();
		int c=scan.nextInt();

		MinMax ob=new MinMax();
		ob.max(a, b, c);
		ob.min(a, b, c);
		
		

	}

}
