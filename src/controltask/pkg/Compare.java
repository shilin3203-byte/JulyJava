package controltask.pkg;

import java.util.Scanner;

public class Compare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Input first integer: ");
		int a=scan.nextInt();
		System.out.println("Input second integer: ");
		int b=scan.nextInt();
		if(a!=b) {
			System.out.println(a+"!="+b);
		}
		if(a<b) {
			System.out.println(a+"<"+b);
		}
		if(a<=b) {
			System.out.println(a+"<="+b);
		}

	}

}
