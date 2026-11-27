package inheritance.pkg;

class Animals
{
	//Data Variable
	String color;
	//Method
	public void eat()
	{
		System.out.println("Animal is eating!!!");
	}
}
class Dog extends Animals
{
	//Data Variable
	String breed="Pug";
	//Method
	public void sound() {
		System.out.println("Dog is barking!!!");
	}
	
}

public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog ob=new Dog();
		//Variables
		System.out.println("Dog color is:"+(ob.color="Grey"));
		System.out.println("Dog breed is:"+ob.breed);
		
		//Method
		ob.eat();
		ob.sound();

	}

}
