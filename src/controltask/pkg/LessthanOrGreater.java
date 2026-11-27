package controltask.pkg;

import java.util.Scanner;

public class LessthanOrGreater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number :");
		int num=scan.nextInt();
		if(num<=100) {
			System.out.println("Less than 100");
			if(num>=50) {
				System.out.println("Greater than 50");
			}
			else {
				System.out.println("Less than 50");
			}
		}
		else {
			System.out.println("Greater than 100");
		}

	}

}
