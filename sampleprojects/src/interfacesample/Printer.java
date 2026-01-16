package interfacesample;

public class Printer implements printable ,Scannable
{
	public void print()
	{
		System.out.println("printing documents");
	}
	
	public void scan()
	{
		System.out.println("scanning documents");
	}
	

	public static void main(String[] args) 
	{
		Printer pin=new Printer();
		pin.print();
		pin.scan();
	}

}
