package controlstatements.pkg;

public class Task6_NestedSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("1. School of Computer Science\r\n"
				+ "	a. Department of informatics\r\n"
				+ "	b. Department of Machine Learning\r\n"
				+ "2. School of Business\r\n"
				+ "	a. Department of commerce\r\n"
				+ "	b. Department of purchasing\r\n"
				+ "3. School of Engineering\r\n"
				+ "	a. Department of Mechanical Engineering\r\n"
				+ "	b. Department of Mechatronics Engineering\n");
		int school=3;
		String department="b";
		
		switch(school) 
		{
		case 1:
			System.out.println("School of Computer Science");
			switch(department)
			{
			case "a":
				System.out.println("Department of informatics");
				break;
			case "b":
				System.out.println("Department of Machine Learning");
				break;
			default:
				System.out.println("Enter valid department name");	
			}
			break;
		case 2:
			System.out.println("School of Business");
			switch(department)
			{
			case "a":
				System.out.println("Department of commerce");
				break;
			case "b":
				System.out.println("Department of purchasing");
				break;
			default:
				System.out.println("Enter valid department name");	
			}
			break;
		case 3:
			System.out.println("School of Engineering");
			switch(department)
			{
			case "a":
				System.out.println("Department of Mechanical Engineering");
				break;
			case "b":
				System.out.println("Department of Mechatronics Engineering");
				break;
			default:
				System.out.println("Enter valid department name");	
			}
			break;
			
			default:
				System.out.println("Enter valid School");
				
		}


	}

}
