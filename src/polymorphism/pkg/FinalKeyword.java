package polymorphism.pkg;

//final
 class Demo{
	public final void display() {
		System.out.println("Demo!!!");
	}
}

public class FinalKeyword extends Demo{
	public void displays() {
		System.out.println("Final");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final float pi=3.144f;
		System.out.println(pi);
		FinalKeyword key=new FinalKeyword();
		key.displays();

	}

}
