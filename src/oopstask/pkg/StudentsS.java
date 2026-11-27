package oopstask.pkg;

public class StudentsS {

	String name;
    int roll_no;

    public static void main(String[] args) {
        // Creating object of Student class
        StudentsS s = new StudentsS();

        // Assigning values
        s.name = "John";
        s.roll_no = 2;

        // Displaying values
        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.roll_no);
    }
}
