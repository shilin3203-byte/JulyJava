package polymorphism.pkg;

class Vehicle{
	int maxspeed=120;

}
class Bike extends Vehicle{
	int maxspeed=80;
	public void display()
	{
		System.out.println(maxspeed);
		System.out.println(super.maxspeed);
	}
	
}

public class SuperKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike b=new Bike();
		b.display();

	}

}
