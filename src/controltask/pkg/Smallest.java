package controltask.pkg;

import java.util.Scanner;

public class Smallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your first number:");
		int a=scan.nextInt();
		System.out.println("Enter your second number:");
		int b=scan.nextInt();
		System.out.println("Enter your third number:");
		int c=scan.nextInt();
		if(a<b && a<c) {
			System.out.println("Smallest number is:"+a);
		}
		else if(b<a && b<c) {
			System.out.println("Smallest number is:"+b);
		}
		else {
			System.out.println("Smallest number is:"+c);
		}

	}

}
