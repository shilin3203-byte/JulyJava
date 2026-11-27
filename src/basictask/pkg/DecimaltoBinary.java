package basictask.pkg;

import java.util.Scanner;

public class DecimaltoBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("input decimal number : ");
		int a=scan.nextInt();
		System.out.println(Integer.toBinaryString(a));

	}

}
