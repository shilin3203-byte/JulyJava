package basictask.pkg;

import java.util.Scanner;

public class ThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Inupt the First number : ");
		int a=scan.nextInt();
		System.out.println("Inupt the Second number : ");
		int b=scan.nextInt();
		System.out.println("Inupt the third number : ");
		int c=scan.nextInt();
		boolean result=((a + b) == c || (b + c) == a || (a + c) == b);
		System.out.println("The result is:"+result);

	}

}
