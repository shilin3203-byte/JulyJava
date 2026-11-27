package collections.pkg;

import java.util.ArrayDeque;

public class ProgramArrayQueue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayDeque ob=new ArrayDeque();
		ob.add("Shilin");
		ob.add("Dilshin");
		ob.add("Anil");
		ob.add("Rajina");
		System.out.println(ob);
		System.out.println("Top element:"+ob.peek());
		ob.pop();
		System.out.println(ob);
		System.out.println("First Element:"+ob.peekFirst());
		System.out.println("Last Element:"+ob.peekLast());
		ob.pollFirst();
		System.out.println(ob);
		ob.pollLast();
		System.out.println(ob);
		

	}

}
