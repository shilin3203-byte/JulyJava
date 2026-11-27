package controltask.pkg;

import java.util.Scanner;

public class Check100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your number:");
		int num=scan.nextInt();
		if(num>100) {
			System.out.println("Greater than 100");
		}
		else if(num<100) {
			System.out.println("Less than 100");
		}
		else {
			System.out.println("equal to 100");
		}

	}

}
