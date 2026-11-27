package controltask.pkg;

import java.util.Scanner;

public class Department1 {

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
				+ "	b. Department of Mechatronics Enginearing");
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter School:");
		String school=scan.nextLine();
		System.out.println("Enter Department:");
		String department=scan.nextLine();
		switch(school) {
		case "School of Computer Science":
			System.out.println("School of Computer Science");
			switch(department) {
				case "Department of informatics":
				System.out.println("Department of informatics");
				break;
				case "Department of Machine Learning":
				System.out.println("Department of Machine Learning");
				break;
				default:
					System.out.println("Enter a valid department");
				
			}
			break;
		case "School of Business":
			System.out.println("School of Business");
			switch(department) {
				case "Department of commerce":
				System.out.println("Department of commerce");
				break;
				case "Department of purchasing":
				System.out.println("Department of purchasing");
				break;
				default:
					System.out.println("Enter a valid department");
			
			}
			break;
		case "School of Engineering":
			System.out.println("School of Engineering");
			switch(department) {
				case "Department of Mechanical Engineering":
				System.out.println("Department of Mechanical Engineering");
				break;
				case "Department of Mechatronics Enginearing":
				System.out.println("Department of Mechatronics Enginearing");
				break;
				default:
					System.out.println("Enter a valid department");
			}
			break;
			default:
			System.out.println("Enter a valid school");
		}
		

	}

}
