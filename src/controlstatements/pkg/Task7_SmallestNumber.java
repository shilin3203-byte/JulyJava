package controlstatements.pkg;

import java.util.Scanner;

public class Task7_SmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter 3 numbers");
		System.out.println("Enter first number");
		a=scan.nextInt();
		System.out.println("Enter second numbers");
		b=scan.nextInt();
		System.out.println("Enter third numbers");
		c=scan.nextInt();
		
		if(a<b && a<c)
		{
			System.out.println("\nSmallest number is "+a);
		
		}
		else if(b<a && b<c)
		{
			System.out.println("\nSmallest number is "+b);
		}
		else
		{
			System.out.println("\nSmallest number is "+c);
		}

	}

}
