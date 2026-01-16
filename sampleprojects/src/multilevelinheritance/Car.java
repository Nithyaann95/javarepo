package multilevelinheritance;

public class Car extends Bike

{
	static int price3=200000;
	void car1()
	{
		System.out.println("car contains different categories");
	}
	
	

	public static void main(String[] args) 
	
	{
	Car c=new Car();
	c.car1();
	System.out.println("car price  :" + price3);
	c.bike1();
	System.out.println("Bike price  :" +price2);
	vechicles v=new vechicles();
	v.vech();
	System.out.println("Total Vechicles Price :" + price);
	
	}

}
