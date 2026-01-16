package superwithconstructor;



public class parent 
{
	int x=101; // variable adding
	
	parent (int a)   // constructor
	{
		this("hello");
		System.out.println("this is parent constructor:" +a);
	}
	parent (String b)
	{
		System.out.println("this is String argument:" +b);
	}
	void show()
	
	{
		System.out.println("this is parentshow method : " +x);
	}
}
