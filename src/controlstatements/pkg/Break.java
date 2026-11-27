package controlstatements.pkg;

public class Break {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*//Till 3
		for(int i=1;i<=5;i++) 
		{
			System.out.println(i);
			if(i==3)
			{
				break;
			}
		}*/
		//Till 2 3
		outer:for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				System.out.println(i+""+j);
				if(i==2 && j==3)
				{
					break outer;
				}
				System.out.println();
			}
		}

	}

}
