package exceptionhandling;

public class voting 
 
{
static void checkage(int age)throws InvalidAgeException
{
	if (age<18)
	{
		throw new InvalidAgeException("age must be 18 or above");
	}
}


public static void main(String agrs[])
{
	try
	{
		checkage(16);	
	}
	catch(InvalidAgeException i)
	{
		System.out.println(i.getMessage());
	}
}
}
