package operators.pkg;

public class UnaryOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1.Unary minus
		int num1=100;
		num1=-num1;
		System.out.println("Unary  minus= "+num1);
		
		//2.Not !
		boolean val= true;
		System.out.println("!Val= "+ !val);
		
		//3.Increment operators
		//Post increment
		int i=10;
		i++;
		System.out.println("I++ => "+ i);
		
		//Post increment
		int x=12;
		++x;
		System.out.println("++X => "+ x);
		
		//4.Decrement operators
		//Post decrement
		int j=17;
		j--;
		System.out.println("J-- => "+ j);
		
		//Pre decrement
		int y=21;
		--y;
		System.out.println("--Y => "+ y);
		
		//Bitwise operator
		int q=9;
		q=~q;
		System.out.println("~Q => "+ q);
		
		
	}
}