package collections.pkg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Linkedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//List-Array List
				LinkedList li=new LinkedList();
				
				//Add
				li.add(12);
				li.add("Shilin");
				li.add(40);
				li.add("Abhinandh");
				
				//display collection
				System.out.println("Elements : "+li);
				
				//display random elements in collection
				System.out.println("1st index value: "+(li.get(1)));
				
				li.add(72);
				li.add(39);
				li.add("Sreedev");
				li.add(40);
				
				//Size
				int size=li.size();
				System.out.println("Collection size: "+size);
				
				//convert collection to Array
				Object[] arr=li.toArray();
				for(int i=0;i<arr.length;i++)
				{
					System.out.println("Array elements are: " +arr[i]);
				}
				
				//display sequentially
				for(int i=0;i<li.size();i++) {
					System.out.println(li.get(i));
				}
				
				//remove particular data
				li.remove(6);
				System.out.println(li);
				
				//Collection transferring to another collection
				List<Integer> li1=new ArrayList<Integer>();
				li1.addAll(li);
				System.out.println("New Collections: "+li1);
				
				//contains
				System.out.println(li.contains(40));
				
				//Iteration
				Iterator itr=li.iterator();
				while(itr.hasNext()) {
					System.out.println(itr.next());
				}
				
				//removeall
				li1.removeAll(li1);
				System.out.println(li1);
				

	}

}
