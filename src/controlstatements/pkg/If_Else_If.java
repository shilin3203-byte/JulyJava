package controlstatements.pkg;

public class If_Else_If {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String browser= "Chrome";
		//String browser= "Safari";
		if(browser=="Edge")
		{
			System.out.println("Edge browser is loading");
		}
		else if(browser=="Firefox")
		{
			System.out.println("Firefox browser is loading");
		}
		else if(browser=="Chrome")
		{
			System.out.println("Chrome browser is loading");
		}
		else
		{
			System.out.println("Select a valid browser");
		}
	}

}
