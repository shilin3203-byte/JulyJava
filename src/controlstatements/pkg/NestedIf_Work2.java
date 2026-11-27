package controlstatements.pkg;

import java.util.Scanner;

public class NestedIf_Work2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Please enter your age");
		int age=scan.nextInt();
		System.out.println("Please enter your Weight");
		float weight=scan.nextFloat();
		
		if(age>=18)
		{
			if(weight >= 50)
			{
				System.out.println("Eligible to donate blood");
			}
			else
			{
				System.out.println("Not eligible to donate blood");
			}
			
		}
		else
		{
			System.out.println("Not eligible to donate blood");
		}
		    
		        

		


	}

}
