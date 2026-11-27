package controlstatements.pkg;

public class NestedForloop2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*//Outer loop i=> Row
				for(int i=5;i>=1;i--)
				{
					//Inner loop j=> Column
					for(int j=i;j>=1;j--)
					{
						System.out.print(i);
					}
					System.out.println();
				}*/
		for(int i=5;i>=1;i--)
		{
			//Inner loop j=> Column
			for(int j=1;j<=i;j++)
			{
				System.out.print(i);
			}
			System.out.println();
		}

	}

}
