package exceptionhandling;

public class demo 
{
	public static void main(String args[])
	{
		try
		{
			int a=3/0;
		}
		
		catch(ArithmeticException ae)
		{
			System.out.println(ae.getMessage());
			System.out.println("PrintStackTrace is : ");
			ae.printStackTrace();
		}

}
}