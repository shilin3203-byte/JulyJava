package stringtask.pkg;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a String :");
		String val=scan.nextLine();
		int count=val.length();
		String rev="";
		for(int i=(count-1);i>=0;i--) {
			rev=rev+(val.charAt(i));
			
		}
		System.out.println("Reverse:"+rev);
		

	}

}
