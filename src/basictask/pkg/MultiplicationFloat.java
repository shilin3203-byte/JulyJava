package basictask.pkg;

import java.util.Scanner;

public class MultiplicationFloat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Multiplication of Floating numners\n");
		System.out.println("Enter the first number:");
		float a=scan.nextFloat();
		System.out.println("Enter the second number:");
		float b=scan.nextFloat();
		System.out.println("Value = "+(a*b));

	}

}
