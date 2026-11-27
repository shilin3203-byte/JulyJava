package oopstask.pkg;

class Parent {
    void displayParent() {
        System.out.println("This is parent class");
    }
}

class Child extends Parent {
    void displayChild() {
        System.out.println("This is child class");
    }
}

public class ParentAndChild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  // Object of Parent class
        Parent p = new Parent();

        // Object of Child class
        Child c = new Child();

        // 1. Method of parent class by object of parent class
        p.displayParent();

        // 2. Method of child class by object of child class
        c.displayChild();

        // 3. Method of parent class by object of child class
        c.displayParent();

	}

}
