package set_interface_sample;

import java.util.HashSet;
import java.util.Set;

public class setsample 
{
	public static void main(String args[])
	{
		Set<String>names=new HashSet<>();
		names.add("Nithya");
	    names.add("Athira");
	    names.add("Shilpa");
	    names.add("Soofi");
	    names.add("Vinisha");
	    names.add("Ashna");
	    
	    System.out.println(names);
	    System.out.println(); 
	    
	    System.out.println(names.contains("Nithya")); // checking if the name is contain or not
	    System.out.println();
	    
	    names.remove("Vinisha");
	    System.out.println(names); // removing the name vinisha
	    System.out.println();
	    
	    
	    for(String n:names)
	    {
	    	System.out.print(n +",");  // for loop
	    }
	  
	    
	    System.out.println();
	    System.out.println(names.size());  // checking the size of the element
	    System.out.println();
	    
	    Set<String>moreName=new HashSet<>(); // adding one more set names
	    moreName.add("Athira");
	    moreName.add("Ann");
	    System.out.println(moreName);
	    System.out.println();
	    
	    System.out.println(moreName.isEmpty()); // checking is that empty 
	    System.out.println();
	    
	    names.addAll(moreName);
	    System.out.println("After addAll() : " + names); // combining both name and morename
	    System.out.println();
	    
	    
	    Set<String>temp=new HashSet<>(names);  // only to print the common elements
	    temp.retainAll(moreName);
	    System.out.println("After retainAll() : " + temp);
	    System.out.println();
	  
	    Set<String>temp2=new HashSet<>(names);   // removing common elements
	    temp2.removeAll(moreName);
	    System.out.println("After removeAll() : " + temp2);
	    System.out.println();
	    
	    
	   names.clear();
	   System.out.println("After clear()is names empty : " + names.isEmpty());
	 
	    
	   
	    
	    	
	}

}
