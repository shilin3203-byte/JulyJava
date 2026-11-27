package polymorphism.pkg;
class Vehicle1{
	public void display()
	{
		System.out.println("maxspeed=120");
	}
	

}
class Bike1 extends Vehicle1{
	public void display()
	{
		System.out.println("maxspeed=80");
		super.display();
	}
	
}

public class SuperKeyInMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike ob=new Bike();
		ob.display();

	}

}
