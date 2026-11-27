package operators.pkg;

public class LogicalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Logical operators ==,!=, &&,||
		
		int num1=100,num2=20;
		boolean a= num1==num2;
		boolean b= num1!=num2;
		System.out.println("a="+a+"\t  b="+b);
		System.out.println("Logical NOT==>!(num1>num2)= " +!(num1>num2));
		System.out.println("Logical AND a&&b= " +(a&&b));
		System.out.println("Logical OR a||b= " +(a||b));
		

	}

}
