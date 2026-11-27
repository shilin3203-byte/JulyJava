package arraystring.pkg;

public class SingleDimensionArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Array declaration
		int arr[]=new int[5];
		
		//array initialization
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;
		
		//random access
		System.out.println("3rd index value: "+arr[3]);
		
		//sequential access
		System.out.println("Array elements");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		//Array declaration with initialization
		int marks[]= {21,44,57,85,84,99};
		
		//random access
				System.out.println("3rd position value: "+marks[2]);
				
		//sequential access
				
				System.out.println("Array elements");
				for(int i=0;i<marks.length;i++)
				{
					System.out.println(marks[i]);
				}		

	}

}
