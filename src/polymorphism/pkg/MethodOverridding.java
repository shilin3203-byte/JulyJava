package polymorphism.pkg;
class Birds{
	public void sound() {
		System.out.println("Tweet....Tweet!");
	}
}
class Duck extends Birds{
	public void sound() {
		System.out.println("Quack....Quack!");
	}
}

public class MethodOverridding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Subclass object creation
		Duck ob=new Duck();
		ob.sound();
		
		//Dynamic binding
		Birds ob1=new Duck();
		ob1.sound();
		

	}

}
