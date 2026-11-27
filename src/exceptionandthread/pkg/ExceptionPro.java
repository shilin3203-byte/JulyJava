package exceptionandthread.pkg;

public class ExceptionPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=100,num2=0;
		try {
			System.out.println("Add = "+(num1+num2));
			System.out.println("Minus = "+(num1-num2));
			
			//System.out.println("Div = "+(num1/num2));
			System.out.println("Mod = "+(num1%num2));
			
		}catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("Mul = "+(num1*num2));

	}

}
