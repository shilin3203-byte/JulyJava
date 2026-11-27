package inheritance.pkg;
class Animals1
{
	//Data Variable
	String color;
	//Method
	public void eat()
	{
		System.out.println("Animal is eating!!!");
	}
}
class Dog1 extends Animals1
{
	//Data Variable
	String breed="Pug";
	//Method
	public void sound() {
		System.out.println("Dog is barking!!!");
	}
	
}

public class HierarchicalInheritance extends Animals1 {
	int age=10;
	public void hobby()
	{
		System.out.println("Playing");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog1 ob=new Dog1();
		//Variables
		System.out.println("Dog color is:"+(ob.color="Grey"));
		System.out.println("Dog breed is:"+ob.breed+"\n");
		
		//Method
		ob.eat();
		ob.sound();
		System.out.println("\n");
		
		HierarchicalInheritance ob1=new HierarchicalInheritance();
		//Variables
		System.out.println("Cat color is:"+(ob1.color="White"));
		System.out.println("Cat breed is:"+ob1.age+"\n");
		
		//Method
		ob1.eat();
		ob1.hobby();
				
		

	}

}
