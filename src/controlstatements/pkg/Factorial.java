package controlstatements.pkg;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=scan.nextInt();
		int b=1;
		while(a>0)
		{
			b=b*a;
			a--;
		}
		System.out.println(b);

	}

}
