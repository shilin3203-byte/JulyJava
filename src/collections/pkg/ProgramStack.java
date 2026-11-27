package collections.pkg;

import java.util.Stack;

public class ProgramStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method
		Stack li=new Stack();
		li.push("Shilin");
		li.push("Dilshin");
		li.push("Anil");
		li.push("Rajina");
		System.out.println(li);
		System.out.println(li.get(2));
		
		//Top element
		System.out.println("Top element:"+li.peek());
		li.pop();
		for(int i=0;i<li.size();i++)
		{
			System.out.println(li.get(i));
		}


	}

}
