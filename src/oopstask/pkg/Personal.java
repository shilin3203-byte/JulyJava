package oopstask.pkg;

class Person {
    // Private instance variables
    private String name;
    private int age;
    private String country;

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter for country
    public String getCountry() {
        return country;
    }

    // Setter for country
    public void setCountry(String country) {
        this.country = country;
    }
}

public class Personal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create Person object
        Person person = new Person();

        // Set values using setter methods
        person.setName("John");
        person.setAge(25);
        person.setCountry("India");

        // Display values using getter methods
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());

	}

}
