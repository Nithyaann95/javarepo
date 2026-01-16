package interfacesample;

public class HDFC implements RBI


{
	public void recurringDeposit(int amount,int years)
	{
	double maturityamount;
	maturityamount=amount + (amount * interstrate * years)/100;
	
	System.out.println("deposited amount :" + amount);
	
	System.out.println("Duration :" + years);
	System.out.println("interstrate :" + interstrate);
	System.out.println("maturityamount :" + maturityamount);
}

	
	public static void main(String[] args) 
	{
		HDFC hd=new HDFC();
		hd.recurringDeposit(5000, 3);// TODO Auto-generated method stub

	}

	}
