package controlstatements.pkg;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=scan.nextInt();
		int c=0;
		while(a>0)
		{
			int b=a%10;
			c=c*10+b;
			 a=a/10;
			
		}
		System.out.println("Reverse = "+ c);

	}

}
