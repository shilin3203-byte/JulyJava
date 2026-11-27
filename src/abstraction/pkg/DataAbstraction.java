package abstraction.pkg;
abstract class Vehicles{
	abstract public void start(); //abstract method
	public void sound() //non-abstract method
	{
		System.out.println("Beep..Beep..");
	}
	
}
class Bike extends Vehicles{

	@Override
	public void start() {
		// TODO Auto-generated method stub
		System.out.println("Kick Start!!");
	}
	
}

public class DataAbstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike b=new Bike();
		b.start();
		b.sound();

	}

}
