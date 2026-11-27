package operators.pkg;

public class TernaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Ternary Operator
		
		//First
		int num1=10, num2=20;
		int res=(num1>num2)?(num1+num2):(num1-num2);
		System.out.println("Result= "+res);
		
		//Second
		int a=7;
		String val=(a>0)?"Positive":"Negative";
		System.out.println("Result= "+val);
		

	}

}
