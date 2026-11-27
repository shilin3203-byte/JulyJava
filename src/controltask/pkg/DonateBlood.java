package controltask.pkg;

import java.util.Scanner;

public class DonateBlood {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Age :");
		int age=scan.nextInt();
		System.out.println("Enter the Weight :");
		int weight=scan.nextInt();
		if(age>=18) {
			if(weight >= 50) {
				System.out.println("Eligible to donate blood");
			}
			else {
				System.out.println("Not eligible");
			}
		}
		else {
			System.out.println("Not eligible");
		}
		

	}

}
