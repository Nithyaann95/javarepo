package exceptionhandling;

public class ThrowsSample 
{

	static void divide1(int a,int b)throws ArithmeticException
	{
		int result=a/b;
		System.out.println(result);
	}
	public static void main(String args[])
	{
		try
		{
			divide1(10,0);
		}
		catch(ArithmeticException ae)
		{
		System.out.println("Exception handled");
		
	    }
	
    }
	private static void divide(int a, int b) {
		// TODO Auto-generated method stub
		
	}
}
