package controlstatements.pkg;

import java.util.Scanner;

public class WhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the starting number\t");
		int a=scan.nextInt();
		System.out.println("Enter the ending number");
		int b=scan.nextInt();
		while(a<=b)
		{
			System.out.println(a);
			a++;
		}
		

	}

}
