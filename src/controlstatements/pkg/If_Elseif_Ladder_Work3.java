package controlstatements.pkg;

import java.util.Scanner;

public class If_Elseif_Ladder_Work3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=scan.nextInt();
		if(a>100)
		{
			System.out.println("Number is greater than 100");
		}
		else if(a<100)
		{
			System.out.println("Number is less than 100");
		}
		else if(a==100)
		{
			System.out.println("Number is 100");
		}

	}

}
