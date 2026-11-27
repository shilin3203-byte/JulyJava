package methodsconstructure.pkg;

import java.util.Scanner;

public class MethodCategories {
	//1.Function with no return type & no parameters
	public void add()
	{
		int num1=5,num2=7;
		System.out.println("Sum="+(num1+num2));
	}
	
	//2.Function with no return type & with parameters
	public void sum(float a,float b)
	{
		float sum;
		sum=a+b;
		System.out.println("Sum="+sum);
	}
	
	//3.Function with return type & no parameters
	public static int sum1()
	{
		int a=10,b=7;
		return a+b;
	}
	//4.Function with return type & with parameters
	 public static float sum2(float a,float b)
	 {
		 return a+b;
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodCategories ob=new MethodCategories();
		ob.add();
		ob.sum(12.41f, 13.32f);
		int sum=sum1();
		System.out.println("Sum="+sum);
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter 2 floating point numbers:");
		float a=scan.nextFloat();
		float b=scan.nextFloat();
		System.out.println("Sum="+sum2(a,b));
		

	}

}
