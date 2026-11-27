package methodsconstructure.pkg;

public class Methods {
	public void maximum()//Instance method
	{
		int a=20,b=25;
		if(a>b)
		{
			System.out.println("Maximum value: "+a);
			
		}
		else {
			System.out.println("Maximum value: "+b);
		}
	}
	
	public static void addition() //Static method
	{
		int a=67,b=22;
		System.out.println("Sum ="+(a+b));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Maximum vakue:"+Math.max(10, 8));
		Methods ob=new Methods();
		ob.maximum();
		addition();
		

	}

}
