package controlstatements.pkg;

public class NestedIfStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=-100;
		if(num>0)
		{
			if(num%2==0)
			{
			System.out.println(num+" is Even and Positive number");
			}
			else
			{
			System.out.println(num+" is Odd and Positive number");
			}
		}
		else
		{
			if(num%2==0)
			{
				System.out.println(num+" is Even and Negative number");
			}
			else
			{
				System.out.println(num+" is Odd and Negative number");
			}
		}

	}

}
