package abstraction_assignment;

public class fulltimeemployee extends employee
{

	fulltimeemployee(double paymenthours)
	{
		super(paymenthours);
		
	}

	@Override
	void calculateSalary() 
	{
		double salary=paymenthours*8;
		System.out.println("fulltime employee salary :" + salary);
		
	}
	
	public static void method(String args[])
	{
		contractor c=new contractor(1000,5);
		fulltimeemployee f=new fulltimeemployee(2000);
		c.calculateSalary();
		f.calculateSalary();
	}
}




