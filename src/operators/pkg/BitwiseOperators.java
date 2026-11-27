package operators.pkg;

public class BitwiseOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Bitwise Operators
		int n1=2,n2=3;
		System.out.println("Binary value of n1= "+Integer.toBinaryString(n1));
		
		//Bitwise OR (|)
		System.out.println("OR(|)= "+(n1|n2));
		System.out.println("2|3= "+(Integer.toBinaryString(n1|n2)));
		
		//Bitwise AND (&)
		System.out.println("AND(&)= "+(n1&n2));
		System.out.println("2&3= "+(Integer.toBinaryString(n1&n2)));
		
		//Bitwise XOR (^)
		System.out.println("XOR(^)= "+(n1^n2));
		System.out.println("2^3= "+(Integer.toBinaryString(n1^n2)));
		
		//Bitwise Compliment (~)
		System.out.println("Bitwise Compliment (~2)= "+(~n1));
		System.out.println("~2= "+(Integer.toBinaryString(~n1)));
		
		System.out.println("Bitwise Compliment (~3)= "+(~n2));
		System.out.println("~3= "+(Integer.toBinaryString(~n2)));
		

	}

}
