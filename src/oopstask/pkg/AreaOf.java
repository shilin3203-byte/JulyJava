package oopstask.pkg;
//Base class
class Shape {
 public double calculateArea() {
     return 0;
 }
}

//Subclass Circle
class Circle extends Shape {
 private double radius;

 Circle(double radius) {
     this.radius = radius;
 }

 @Override
 public double calculateArea() {
     return Math.PI * radius * radius;
 }
}

//Subclass Rectangle
class Rectangle extends Shape {
 private double length;
 private double width;

 Rectangle(double length, double width) {
     this.length = length;
     this.width = width;
 }

 @Override
 public double calculateArea() {
     return length * width;
 }
}

//Subclass Triangle
class Triangle extends Shape {
 private double base;
 private double height;

 Triangle(double base, double height) {
     this.base = base;
     this.height = height;
 }

 @Override
 public double calculateArea() {
     return 0.5 * base * height;
 }
}

public class AreaOf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(10, 4);
        Triangle triangle = new Triangle(6, 8);

        System.out.println("Area of Circle: " + circle.calculateArea());
        System.out.println("Area of Rectangle: " + rectangle.calculateArea());
        System.out.println("Area of Triangle: " + triangle.calculateArea());

	}

}
