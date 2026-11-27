package arraystring.pkg;

public class ArrayMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String method
		String value= "Hello Luminar";
		System.out.println("String length:"+value.length());
		
		//charAt
		char c=value.charAt(7);
		System.out.println("Character at: "+c);
		
		//String compareTo
		String s="Java";
		String s1="Java";
		String s2="Program";
		String s3="program";
		String s4="JAVA";
		String s5="  Luminar   ";
		System.out.println(s.compareTo(s1));
		System.out.println(s.compareTo(s2));
		
		//concat
		System.out.println(s1.concat(s2));
		
		//contains
		System.out.println(value.contains("Luminar"));
		
		//startsWith
		System.out.println("\nStarts with: ");
		System.out.println(value.startsWith("Hello"));
		System.out.println(value.startsWith("He"));
		System.out.println(value.startsWith("H"));
		
		//endsWith
		System.out.println("\nEnds with: ");
		System.out.println(value.endsWith("Luminar"));
		System.out.println(value.endsWith("nar"));
		System.out.println(value.endsWith("r"));
		System.out.println(value.endsWith("R"));
		
		//equals
		System.out.println("\nChecking equals: ");
		System.out.println(s.equals(s1));
		System.out.println(s.equals(s2));
		
		//equalsIgnoreCase
		System.out.println("\nequalsIgnoreCase: ");
		System.out.println(s2.equalsIgnoreCase(s3));
		
		//toUpperCase
		System.out.println("To upper case:");
		System.out.println(s3.toUpperCase());
		
		//toLowerCase
		System.out.println("To lower case:");
		System.out.println(s4.toLowerCase());
		
		//getByte()
		System.out.println("\ngetBytes:");
		byte b[]=s.getBytes();
		for(int i=0;i<b.length;i++)
		{
			System.out.println(b[i]);
		}
		
		//subString()
		System.out.println("\nsubString");
		System.out.println(value.substring(3,9));
		
		//replace
		System.out.println("\nReplace: ");
		System.out.println(value.replace('a','o'));
		
		//Trim
		System.out.println("\nTrimed:\n" +s5.trim());
		
		

	}

}
