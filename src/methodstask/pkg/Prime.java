package methodstask.pkg;

import java.util.Scanner;

public class Prime {
	public void checkprime(int a) {
		int sum=0;
		for(int i=1;i<=a;i++) {
			if((a%i)==0) {
				sum+=1;
			}
		}
		if(sum==2) {
			System.out.println(a+" is a prime number.");
		}
		else {
			System.out.println(a+" is not a prime number.");
		}
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=scan.nextInt();
		
		Prime ob=new Prime();
		ob.checkprime(a);

	}

}
