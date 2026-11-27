package controlstatements.pkg;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String browser= "Edge";
		//String browser= "Safari";
		
		switch(browser)
		{
		case "Edge":
			System.out.println("Edge browser is loading");
			break;
		
		case "Firefox":
		
			System.out.println("Firefox browser is loading");
			break;
		
		case "Chrome":
		
			System.out.println("Chrome browser is loading");
			break;
		
		default:
		
			System.out.println("Select a valid browser");
		}
	}

}


