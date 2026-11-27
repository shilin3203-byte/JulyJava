package operators.pkg;

public class ShiftOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x=5,y=-5;
		System.out.println(x+"="+ (Integer.toBinaryString(x)));
		System.out.println(y+"="+ (Integer.toBinaryString(y))+"\n");
		
		//Left shit
		System.out.println((x<<2) + "="+(Integer.toBinaryString(x<<2)));

		//Right shit
		System.out.println((x>>2) + "="+(Integer.toBinaryString(x>>2)));
		
		//Unsigned Right shit
		System.out.println((x>>>2) + "="+(Integer.toBinaryString(x>>>2)));
				
		//Left shit
		System.out.println("\n"+(y<<2) + "="+(Integer.toBinaryString(y<<2)));

		//Right shit
		System.out.println((y>>2) + "="+(Integer.toBinaryString(y>>2)));
		
		//Unsigned Right shit
		System.out.println((y>>>2) + "="+(Integer.toBinaryString(y>>>2)));
		
	}

}
