package controltask.pkg;

import java.util.Scanner;

public class Equals4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Input first number: ");
		int a=scan.nextInt();
		System.out.println("Input second number: ");
		int b=scan.nextInt();
		System.out.println("Input third number: ");
		int c=scan.nextInt();
		System.out.println("Input fourth number: ");
		int d=scan.nextInt();
		if((a==b)&&(c==d)) {
			System.out.println("Numbers are equal!");
		}
		else {
			System.out.println("Numbers are not equal!");
		}

	}

}
