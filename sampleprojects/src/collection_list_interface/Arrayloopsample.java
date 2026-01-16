package collection_list_interface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Arrayloopsample 

{

	public static void main (String args[])
	{
		ArrayList<String>fruits=new ArrayList<String>();
		
		
		
		fruits.add("Banana");  // Adding elements to the List
		fruits.add("Orange");
		fruits.add("Pineapple");
		System.out.println(fruits);
		
		fruits.add(0 ,"Grapes");  // Adding elements to the zero index
		System.out.println(fruits);
		
		System.out.println(fruits.get(0)); // get elements from the array list
		
		fruits.set(2 ,"Kiwi"); // use to modify elements in array
		System.out.println(fruits);
		
		fruits.remove(3); // removing particular array list
		System.out.println(fruits);
		
		System.out.println(fruits.size()); //To return the size ,how many elements on Array list
		
		//fruits.clear(); // removing all array list
		//System.out.println(fruits);
		
		Collections.sort(fruits); //sorting means accending order 
		System.out.println(fruits);
		
		
		// for loop :
		
		for(int i=0;i<fruits.size();i++)
		{
			System.out.print(fruits.get(i) +",");
			
		
		System.out.println();
		
		// for each loop :
	
		for(String f:fruits)
		{
			System.out.print(f+",");
		}
		System.out.println();
		
		// Arraylist using integer:
		ArrayList<Integer>numbers=new ArrayList<Integer>();
		numbers.add(1);  // Adding elements to the List
		numbers.add(2);
		numbers.add(3);
		System.out.println(numbers);
		
		
		
		ArrayList list = new ArrayList();
		list.add("java");
		list.add("apple");
		list.add(5);
		list.add(3, 5);   // ✅ corrected index
		list.add(true);
		list.add(5);
		System.out.println(list);
		
		
		Iterator<String>it =fruits.iterator();
		while (it.hasNext())
		{
			System.out.print(it.next() + ",");
		}
	}
}
}