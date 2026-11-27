package basics.pkg;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Widening
		char exp='H';
		int num=exp;
		float val=num;
		System.out.println(exp+"\t"+num+"\t"+val);
		
		//Narrowing
		double v=78.0d;
		int n=(int)v;
		char e=(char)n;
		System.out.println(v+"\t"+n+"\t"+e);
		

	}

}
