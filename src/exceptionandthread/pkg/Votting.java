package exceptionandthread.pkg;

import java.util.Scanner;

public class Votting {

	public static void main(String[] args) throws AgeLimitException {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter you age:");
		int age=scan.nextInt();
		try {
		if(age<18)
		{
			throw new AgeLimitException("Not eligible for votting");
			
		}
		else
		{
			System.out.println("Eligible for votting");
		
		}
		}
		catch(AgeLimitException e)
		{
			//System.out.println(e);
			e.printStackTrace();
		}
		
		System.out.println("Welcome");

	}

}
