package operators.pkg;

public class IncrementDecrement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=20;
		//Increment
		//Post fix
		int val= a++;
		System.out.println("Val= "+val +"\t A="+ a);
		
		//Prefix
		int val1= ++a;
		System.out.println("Val= "+val1 +"\t A="+ a);
		
		//Decrement
		//Post fix
		int val2= a--;
		System.out.println("Val= "+val2 +"\t A="+ a);
		
		//Prefix
		int val3= --a;
		System.out.println("Val= "+val3 +"\t A="+ a);
	}

}
