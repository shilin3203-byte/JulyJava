package controlstatements.pkg;

public class Continue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Skip 3
		/*for(int i=1;i<=5;i++)
		{
			if(i==3)
			{
				continue;
			}
			System.out.println(i);
		}*/
		
		//Skip 2 3
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				if(i==2 && j==3)
				{
					continue;
				}
				System.out.println(i+""+j);
			}
			System.out.println();
		}

	}

}
