package abstraction.pkg;

public class Features implements Birds { //Interface Inheritance

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Birds bob=new Features(); //up-casting
		Features ob=new Features();
		ob.breed();
		ob.sound();

	}

	@Override
	public void sound() {
		// TODO Auto-generated method stub
		System.out.println("Claaa....");
	}

	@Override
	public void breed() {
		// TODO Auto-generated method stub
		System.out.println("abc");
		
	}

}
