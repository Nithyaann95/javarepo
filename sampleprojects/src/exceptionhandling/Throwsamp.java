package exceptionhandling;

public class Throwsamp 

{
	public static void main(String[] args) 
	
	{
		int age=10;
		if (age<18)
		{
			
			throw new ArithmeticException("not eligible"); // manual throw an exception
			//System.out.println("not eligible");
			
		}
		
		    System.out.println("eligible");	
	}

}
