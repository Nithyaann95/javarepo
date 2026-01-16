package Aggregation;

public class Testaggregation 
{
public static void main(String args[])
{
	Address ADS=new Address("pathanamthitta", "kerala", "india");
	Employee EMP=new Employee(1,"Nithya",ADS);
	EMP.display();
	System.out.println();
	Address ADS1=new Address("chennai", "Tamilnadu", "india");
	Employee EMP1=new Employee(2,"Ann",ADS1);
	EMP1.display();
	
}
}
