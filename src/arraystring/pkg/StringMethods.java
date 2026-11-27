package arraystring.pkg;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String Literals- String constant pool
		String s="Luminar";
		String s1="Luminar";
		System.out.println(s==s1);
		
		//+Operators
		s1=s1+" Opens in calicut";
		System.out.println(s1);
		
		//New keyword Heap memory
		String s2=new String("Luminar");
		System.out.println(s==s2);
		
		String s3=new String("Luminar");
		System.out.println(s2==s3);
		
		//equals()
		System.out.println(s2.equals(s3));
		System.out.println(s.equals(s3));
		
		//concat()
		String name="Arun";
		name.concat("Das");
		System.out.println(name);//Immutable
		String newname=name.concat("Das");
		System.out.println(newname);
		
		//StringBuffer
		StringBuffer name1=new StringBuffer("Athul");
		
		//StringBuilder
		StringBuilder name2=new StringBuilder("Thomas");
		
		name1.append(name2);
		System.out.println(name1);//Mutable
		

	}

}
