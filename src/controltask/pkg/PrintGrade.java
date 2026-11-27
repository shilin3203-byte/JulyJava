package controltask.pkg;

import java.util.Scanner;

public class PrintGrade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your mark:");
		int mark=scan.nextInt();
		if(mark>=90) {
			System.out.println("A Grade");
		}
		else if(70<=mark && mark<=89) {
			System.out.println("B Grade");
		}
		else if(50<=mark && mark<=69) {
			System.out.println("C Grade");
		}
		else {
			System.out.println("D Grade");
		}

	}

}
