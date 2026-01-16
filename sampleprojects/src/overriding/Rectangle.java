package overriding;

public class Rectangle extends circle
{
	void draw()
	{
		System.out.println("Drawing a Rectangle");
	}

	public static void main(String[] args)
	{
		shape s=new shape();
		s.draw();
		shape s1=new circle();
		shape s2=new Rectangle();
		s1.draw();
		s2.draw();

	}

}
