package stringtask.pkg;

import java.util.Scanner;

public class StringLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter any String :");
		String val=scan.nextLine();
		int count=val.length();
		System.out.println("The total number of characters in a string is:"+count);
		

	}

}
