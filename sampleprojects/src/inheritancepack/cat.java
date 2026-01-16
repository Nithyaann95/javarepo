package inheritancepack;

public class cat extends Animal 
{
	public static void main(String[] args) {
		cat c=new cat();
		c.eat();
		System.out.println(c.price);
		c.sound();
		System.out.println(c.type);

	}
	int price=1234;
	void eat()
	{
		System.out.println("cat start eat");
	}

}
