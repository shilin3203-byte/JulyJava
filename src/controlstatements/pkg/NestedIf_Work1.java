package controlstatements.pkg;

import java.util.Scanner;

public class NestedIf_Work1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a positive number");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		 if(num<=100)
		 {
			 System.out.println("Less than 100");
			 if(num>=50)
			 {
				System.out.println("Greater than 50"); 
			 }
			 else
			 {
				 System.out.println("Less than 50");

			 }
		 }
		 else
		 {
			System.out.println("Greater than 100"); 
		 }
			    		


	}

}
