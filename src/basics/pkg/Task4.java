package basics.pkg;

import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("======================================");
		String name;
		int age;
		String gender;
		long phno ;
		float mark;
		long course_fee;
		boolean gradutaion_completed;
		Scanner scan= new Scanner(System.in);
		
		System.out.println("Enter you name");
		name=scan.nextLine();
		System.out.println("Enter you age");
		age=scan.nextInt();
		System.out.println("Enter you gender");
		gender=scan.next();
		System.out.println("Enter you phno");
		phno=scan.nextLong();
		System.out.println("Enter you mark");
		mark=scan.nextFloat();
		System.out.println("Enter you Course fee");
		course_fee=scan.nextLong();
		System.out.println("Enter you Graduation completed");
		gradutaion_completed=scan.hasNextBoolean();
		
		//Print Name
		System.out.println("Name :"+ name);
		//Print Age
		System.out.println("Age:"+age);
		//Print gender
		System.out.println("Gender:"+gender);
		//Print Phone number
		System.out.println("Phone number:"+phno);
		//Print Total mark
		System.out.println("Total mark:"+mark);
		//Print Course fee
		System.out.println("Course fee:"+course_fee );
		//Print Institution name
		System.out.println("Graduation completed:"+gradutaion_completed);


	}

}
