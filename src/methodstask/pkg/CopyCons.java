package methodstask.pkg;

public class CopyCons {
	int area;
	
	public CopyCons(int a,int b) {
		area=a*b;
	}
	public void display() {
		System.out.println("Area = "+area);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CopyCons ob=new CopyCons( 10,5);
		ob.display();
		CopyCons ob1=ob;
		ob1.display();

	}

}
