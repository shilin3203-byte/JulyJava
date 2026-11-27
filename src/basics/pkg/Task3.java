package basics.pkg;

public class Task3 {
	String name;
	static String course= "Testing";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age;
		Task3 obj=new Task3();
		System.out.println("Name : "+(obj.name="Shilin"));
		System.out.println("Course : "+course);
		System.out.println("Age : "+(age=25));
		System.out.println('\n');
		
		Task3 stud=new Task3();
		System.out.println("Name : "+(stud.name="Rakesh"));
		System.out.println("Course : "+(course="Developer"));
		System.out.println("Age : "+(age=27));
		System.out.println('\n');
		
		Task3 task=new Task3();
		System.out.println("Name : "+(task.name="Anjali"));
		System.out.println("Course : "+(course="Data analyst"));
		System.out.println("Age : "+(age=21));


	}

}
