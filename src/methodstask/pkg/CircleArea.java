package methodstask.pkg;

public class CircleArea {
	double radius;
	public CircleArea(double radius) {
		this.radius=radius;
	}
	public double area() {
		return (Math.PI*radius*radius);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CircleArea c1=new CircleArea(2.0);
		CircleArea c2=new CircleArea(12);
		CircleArea c3=new CircleArea(24);
		
		System.out.println("Circle 1:");
        System.out.println("Radius = " + c1.radius);
        System.out.println("Area = " + c1.area());

        System.out.println("\nCircle 2:");
        System.out.println("Radius = " + c2.radius);
        System.out.println("Area = " + c2.area());

        System.out.println("\nCircle 3:");
        System.out.println("Radius = " + c3.radius);
        System.out.println("Area = " + c3.area());
		
	}

}
