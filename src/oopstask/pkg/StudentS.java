package oopstask.pkg;

public class StudentS {
	String name;
    int rollNo;
    long phoneNo;
    String address;

    public static void main(String[] args) {

        // First student
        StudentS s1 = new StudentS();
        s1.name = "Sam";
        s1.rollNo = 1;
        s1.phoneNo = 9876543210L;
        s1.address = "Mumbai";

        // Second student
        StudentS s2 = new StudentS();
        s2.name = "John";
        s2.rollNo = 2;
        s2.phoneNo = 9876543211L;
        s2.address = "Delhi";

        // Display details
        System.out.println("Student 1 Details:");
        System.out.println("Name: " + s1.name);
        System.out.println("Roll No: " + s1.rollNo);
        System.out.println("Phone No: " + s1.phoneNo);
        System.out.println("Address: " + s1.address);

        System.out.println();

        System.out.println("Student 2 Details:");
        System.out.println("Name: " + s2.name);
        System.out.println("Roll No: " + s2.rollNo);
        System.out.println("Phone No: " + s2.phoneNo);
        System.out.println("Address: " + s2.address);
    }
}
