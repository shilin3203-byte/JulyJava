package arraystring.pkg;

import java.util.Scanner;

public class MultidimensionalScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the row size");
		int row=scan.nextInt();
		System.out.println("Enter the column size");
		int column=scan.nextInt();
		
		//Deceleration
				int arr[][]=new int[row][column];
				System.out.println("Enter matrix elements");
				for(int i=0;i<row;i++)
				{
					for(int j=0;j<column;j++)
					{
						arr[i][j]=scan.nextInt();
					}
					System.out.println();
				}
				System.out.println("Array elements are: ");
				for(int i=0;i<row;i++)
				{
					for(int j=0;j<column;j++)
					{
						System.out.print(arr[i][j]+" ");
					}
					System.out.println();
				}

	}

}
