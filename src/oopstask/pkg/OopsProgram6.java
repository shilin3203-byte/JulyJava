package oopstask.pkg;
//Superclass
class Shapes5 {
 public double area() {
     return 0;
 }
}

//Subclass Circle
class Circle5 extends Shapes5 {
 double radius;

 Circle5(double radius) {
     this.radius = radius;
 }

 @Override
 public double area() {
     return Math.PI * radius * radius;
 }
}

//Subclass Rectangle
class Rectangle5 extends Shapes5 {
 double length, breadth;

 Rectangle5(double length, double breadth) {
     this.length = length;
     this.breadth = breadth;
 }

 @Override
 public double area() {
     return length * breadth;
 }
}

//Subclass Triangle
class Triangle5 extends Shapes5 {
 double base, height;

 Triangle5(double base, double height) {
     this.base = base;
     this.height = height;
 }

 @Override
 public double area() {
     return 0.5 * base * height;
 }
}

public class OopsProgram6 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shapes5 s1 = new Circle5(5);
		Shapes5 s2 = new Rectangle5(10, 4);
		Shapes5 s3 = new Triangle5(6, 8);

	     System.out.println("Area of Circle = " + s1.area());
	     System.out.println("Area of Rectangle = " + s2.area());
	     System.out.println("Area of Triangle = " + s3.area());
	 }

	}

