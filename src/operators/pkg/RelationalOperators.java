package operators.pkg;

public class RelationalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Relational Operators
		//<,<=,>,>=,==,!=
		int n1=10,n2=7;
		
		//Less than or equal to
		boolean exp1=n1<=n2; //false
		boolean exp2=n2<=n1; //true
		
		//Greater than or equals
		boolean exp3=n1>n2; //true
		boolean exp4=n2>=n1; //false
		
		//Equality
		boolean exp5=n1==n2; //false
		
		//Not equals
		boolean exp6=n1!=n2; //true
		
		System.out.println("n1<=n2 => "+ exp1);
		System.out.println("n2<n1 => "+ exp2);
		System.out.println("n1>n2 => "+ exp3);
		System.out.println("n2>=n1 => "+ exp4);
		System.out.println("n1==n2 => "+ exp5);
		System.out.println("n1!=n2 => "+ exp6);
		
		
	}

}
