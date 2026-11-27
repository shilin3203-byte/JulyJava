package basics.pkg;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1
		int a=10,b=3;
		System.out.println("a%b="+(a%b));
		
		//2
		int num=30,c=4;
		System.out.println("num/c="+(num/c));
		
		//3
		int exp1=4/2+8*(5+2)%3;
		System.out.println("Result1="+exp1);
		
		//4
		int x=10,y=4,z=2;
		int exp2=x+z/x+(z%y)*(z-x);
		System.out.println("Result2="+exp2);
		
		//5
		int exp3=z/x+y*x-(y+x)%z;
		System.out.println("Result3="+exp3);
	}

}
