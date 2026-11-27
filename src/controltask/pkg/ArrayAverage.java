package controltask.pkg;

public class ArrayAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,4,17,7,25,3,100};
		
		int sum=0;
		for(int data: arr) {
			sum=sum+data;
		}
		int leng=arr.length;
		//System.out.println("Length="+leng);
		//System.out.println("Total="+sum);
		int average=sum/leng;
		System.out.println("The average of the said array is:"+average);
		System.out.println("The numbers in the said array that are greater than the average are:");
		for(int data:arr) {
			if(data>average) {
				System.out.println(data);
			}
		}
 
		

	}

}
