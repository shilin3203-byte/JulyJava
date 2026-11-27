package operators.pkg;

public class ArithmeticOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=100, num2=12;
		int sum,sub,mul,mod;
		float div;
		
		sum=num1+num2;
		sub=num1-num2;
		mul=num1*num2;
		div=num1/num2;
		mod=num1%num2;
		
		System.out.println("Sum="+ sum);
		System.out.println("Sub="+ sub);
		System.out.println("Mul="+ mul);
		System.out.println("Div="+ div);
		System.out.println("Mod="+ mod);
		
		int exp= num1+(num1-num2)*num1/num2%num2;
		System.out.println("\nResult="+exp);

	}

}
