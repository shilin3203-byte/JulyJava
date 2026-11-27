package arraytask.pkg;

public class ArrayAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,7,23,12,45};
		System.out.println("Arrya elements are: ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		float count=arr.length;
		float total=0;
		for(int i=0;i<count;i++) {
			total=total+arr[i];
			
		}
		System.out.println("Total:"+total);
		float avg=total/count;
		System.out.println("Average : "+avg);

	}

}
