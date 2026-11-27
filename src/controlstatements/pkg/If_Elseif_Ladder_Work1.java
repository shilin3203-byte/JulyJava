package controlstatements.pkg;

import java.util.Scanner;

public class If_Elseif_Ladder_Work1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your mark");
		int mark=scan.nextInt();
		if(mark>=90)
		{
			System.out.println("Grade A");
		}
		else if(mark<=89 && mark>=70)
		{
			System.out.println("Grade B");
		}
		else if(mark<=69 && mark>=50)
		{
			System.out.println("Grade C");
		}
		else if(mark<50)
		{
			System.out.println("Grade D");
		}


	}

}
