package superinheritance;

public class child1 extends parent
{
  int y=20;
	void show()
	{
		super.show();
		System.out.println("child show method : " + y);
		System.out.println(super.x); // variable from super cls
	}
	public static void main(String[] args) 
	{
		child1 c=new child1();
		c.show();

	}

}
