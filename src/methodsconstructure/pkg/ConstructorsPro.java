package methodsconstructure.pkg;

public class ConstructorsPro {
	//Default Constructors
	int a=20,b=14;
	int area;
	
	public ConstructorsPro()
	{
		area=a*b;
		System.out.println("Area ="+area);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorsPro ob=new ConstructorsPro();
		
	}

}
