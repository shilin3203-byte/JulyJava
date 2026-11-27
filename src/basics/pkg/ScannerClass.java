package basics.pkg;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		
		//Variable declaration
		System.out.println("Enter your name");
		String name=scan.next();
		System.out.println("Enter your Age");
		int age=scan.nextInt();
		System.out.println("Enter your Marks");
		float mark=scan.nextFloat();
		
		//Print out put
		System.out.println('\n');
		System.out.println(name);
		System.out.println(age);
		System.out.println(mark);
		

	}

}
