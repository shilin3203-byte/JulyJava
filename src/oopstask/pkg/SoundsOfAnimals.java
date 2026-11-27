package oopstask.pkg;
//Abstract class
abstract class Animal {
 
 // Abstract method
 abstract void sound();
}

//Lion class
class Lion extends Animal {
 
 @Override
 void sound() {
     System.out.println("Lion roars");
 }
}

//Tiger class
class Tiger extends Animal {
 
 @Override
 void sound() {
     System.out.println("Tiger growls");
 }
}


public class SoundsOfAnimals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal lion = new Lion();
        Animal tiger = new Tiger();

        lion.sound();
        tiger.sound();

	}

}
