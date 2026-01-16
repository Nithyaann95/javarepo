package collection_list_interface;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylistsample 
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
		
		
		
	}
}
