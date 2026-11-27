package controlstatements.pkg;

public class Task12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=9;i=i+2)
		{
			for(int k=i;k<=9;k=k+2)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				
				System.out.print("*");
	
			}
			System.out.println();

		}

		for(int i=9;i>=1;i=i-2)
		{
			
			for(int k=i;k<=9;k=k+2)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				
				System.out.print("*");
	
			}
			System.out.println();

	}

	}

}
