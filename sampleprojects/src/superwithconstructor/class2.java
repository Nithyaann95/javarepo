package superwithconstructor;


public class class2 extends parent
{
  int y=20;
  
  class2()   // constructor
  {
	  super(123);
	  System.out.println("child");
  }
	void show()
	{
		super.show();
		System.out.println("child show method : " + y);
		System.out.println(super.x); // variable from super cls
	}
	public static void main(String[] args) 
	{
		class2 c=new class2();
		c.show();

	}

}