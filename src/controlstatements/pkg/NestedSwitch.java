package controlstatements.pkg;

public class NestedSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String qualification="PG";
		String course="MCA";
		
		switch(qualification) 
		{
		case "PG":
			System.out.println("Qualification: PG");
			switch(course)
			{
			case "MSC":
				System.out.println("Course: MSC");
				break;
			case "MTech":
				System.out.println("Course: MTech");
				break;
			case "MCA":
				System.out.println("Course: MCA");
				break;
			default:
				System.out.println("Enter valid Course");
					
			}
			break;
			default:
				System.out.println("Enter valid Qualification");
				
		}

	}

}
