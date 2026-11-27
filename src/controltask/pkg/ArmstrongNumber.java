package controltask.pkg;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=500;i++) {
			int sum=0;
			int a=i;
			while(a>0)
			{
				int b=a%10;
				sum+=b*b*b;
				a=a/10;
				
			}
			if(sum==i) {
				System.out.println(i);
			}
			
			
		}

	}

}
