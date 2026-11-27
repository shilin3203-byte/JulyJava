package collections.pkg;

import java.util.Vector;

public class ProgramVector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector li=new Vector();
		li.add("Shilin");
		li.add("Dilshin");
		li.add("Anil");
		li.add("Rajina");
		System.out.println(li);
		System.out.println(li.get(2));
		for(int i=0;i<li.size();i++)
		{
			System.out.println(li.get(i));
		}

	}

}
