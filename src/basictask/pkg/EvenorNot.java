package basictask.pkg;

import java.util.Scanner;

public class EvenorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int a=s.nextInt();
		String val=(a%2==0)?"Even number!!":"Odd!!";
		System.out.println(val);

	}

}
