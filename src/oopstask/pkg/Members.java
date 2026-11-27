package oopstask.pkg;

class Member  {
    String name;
    int age;
    String phoneNumber;
    String address;
    double salary;

    // Method to print salary
    void printSalary() {
        System.out.println("Salary: " + salary);
    }
}

class Employee extends Member {
    String specialization;
}

class Manager extends Member {
    String department;
}

public class Members {
    public static void main(String[] args) {

        // Employee object
        Employee emp = new Employee();
        emp.name = "Rahul";
        emp.age = 25;
        emp.phoneNumber = "9876543210";
        emp.address = "Bangalore";
        emp.salary = 50000;
        emp.specialization = "Software Development";

        // Manager object
        Manager mgr = new Manager();
        mgr.name = "Priya";
        mgr.age = 35;
        mgr.phoneNumber = "9871234567";
        mgr.address = "Chennai";
        mgr.salary = 80000;
        mgr.department = "IT";

        // Employee Details
        System.out.println("Employee Details:");
        System.out.println("Name: " + emp.name);
        System.out.println("Age: " + emp.age);
        System.out.println("Phone Number: " + emp.phoneNumber);
        System.out.println("Address: " + emp.address);
        System.out.println("Specialization: " + emp.specialization);
        emp.printSalary();

        System.out.println();

        // Manager Details
        System.out.println("Manager Details:");
        System.out.println("Name: " + mgr.name);
        System.out.println("Age: " + mgr.age);
        System.out.println("Phone Number: " + mgr.phoneNumber);
        System.out.println("Address: " + mgr.address);
        System.out.println("Department: " + mgr.department);
        mgr.printSalary();
    }
}