package stringtask.pkg;

public class SwapTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "Good";
		String str2 = "Morning";
		System.out.println("Before swapping:");
		System.out.println("String1:"+str1);
		System.out.println("String2:"+str2+"\n");

		String temp = str1;
		str1 = str2;
		str2 = temp;
		System.out.println("After swapping:");
		System.out.println("String1:"+str1);
		System.out.println("String2:"+str2);
		

	}

}
