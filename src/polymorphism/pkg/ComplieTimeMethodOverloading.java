package polymorphism.pkg;

public class ComplieTimeMethodOverloading {
	public void add()
	{
		int a=10,b=21,sum;
		sum=a+b;
		System.out.println("Sum="+sum);
	}
	public void add(int a, int b)
	{
		System.out.println("Sum="+(a+b));
	}
	public void add(int a, int b, int c)
	{
		System.out.println("Sum="+(a+b+c));
	}
	public void add(float a,int b)
	{
		System.out.println("Sum="+(a+b));
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ComplieTimeMethodOverloading ob=new ComplieTimeMethodOverloading();
		ob.add();
		ob.add(12.45f, 10);
		ob.add(12, 24);
		ob.add(12, 34, 22);
	

	}

}
