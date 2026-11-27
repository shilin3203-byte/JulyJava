package arraystring.pkg;

public class MultiDimensionalArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Deceleration
		int arr[][]=new int[2][2];
		
		//Initialization
		arr[0][0]=10;
		arr[0][1]=20;
		
		arr[1][0]=30;
		arr[1][1]=40;
		
		System.out.println("Random element: "+arr[1][1]);
		System.out.println("Matrix elements");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		//Declaration with initialization
		
		int marks[][]= {{1,2,3},{4,5,6}};
		for(int i=0;i<marks.length;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(marks[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}
}
