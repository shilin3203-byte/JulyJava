package methodsconstructure.pkg;

public class ConstructorsPara {
	//Parameterized Constructors
		int area;
		
		public ConstructorsPara(int a,int b)
		{
			area=a*b;
			System.out.println("Area ="+area);
		}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorsPara ob=new ConstructorsPara(12,21);

	}

}
