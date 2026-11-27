package methodstask.pkg;

import java.util.Scanner;

public class VoterEligible {
	public void eligibility(int a) {
	if(a>=18) {
		System.out.println("You are eligible to vote.");
	}
	else {
		System.out.println("Sorry, You can vote after "+(18-a) + " years.");
	}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your age:");
		
		int a=scan.nextInt();

		VoterEligible ob=new VoterEligible();
		ob.eligibility(a);
		
	}

}
