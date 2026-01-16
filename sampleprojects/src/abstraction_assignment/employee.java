package abstraction_assignment;

public abstract class employee 
{
	double paymenthours;
	employee(double paymenthours)
	{
	this.paymenthours=	paymenthours;
	}
abstract void calculateSalary();
}
