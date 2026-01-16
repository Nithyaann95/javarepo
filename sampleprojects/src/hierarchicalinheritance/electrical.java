package hierarchicalinheritance;

public class electrical extends Bike
{
	void music()
	{
		System.out.println("play music");
		
	}

	public static void main(String[] args) 
	{
		glamour g=new glamour();
		g.clutch();
		g.mirror();
		g.Break();
		
		electrical ebike=new electrical();
		ebike.music();
		ebike.mirror();
		ebike.Break();
		

	}

}
