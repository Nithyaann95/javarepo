package abstraction_assignment;

public class contractor extends employee 
{
	
int workinghours;
contractor(double paymenthours,int workinghours) 
{
		super(paymenthours);
		this.workinghours=workinghours;
}

void calculateSalary()
{
	double contractsalary=paymenthours*workinghours;
	System.out.println("contract base  salary :" +contractsalary );
	
}


}
