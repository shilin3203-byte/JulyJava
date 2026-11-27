package controlstatements.pkg;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=scan.nextInt();
		for(int i=1;i<=10;i++)
		{
			int b=i*a;
			System.out.println(i+"*"+a+"="+b);
		}

	}

}
