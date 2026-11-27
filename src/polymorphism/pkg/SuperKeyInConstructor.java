package polymorphism.pkg;
class Vehicle2{
	public Vehicle2()
	{
		System.out.println("maxspeed=120");
	}
	public Vehicle2(int maxspeed)
	{
		System.out.println("maxspeed="+maxspeed);
	}

}
class Bike2 extends Vehicle2{
	public Bike2()
	{
		super(200);
		System.out.println("maxspeed=80");
	}
	
}

public class SuperKeyInConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike2 ob=new Bike2();

	}

}
