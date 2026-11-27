package methodsconstructure.pkg;

public class CopyConstructors {
	//Copy Constructors
			int area;
			
			public CopyConstructors(int a,int b)
			{
				area=a*b;
			}
			
			public void display()
			{
				System.out.println("Area ="+area);
			}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CopyConstructors ob=new CopyConstructors(12,56);
		ob.display();
		CopyConstructors ob1=ob;
		ob1.display();

	}

}
