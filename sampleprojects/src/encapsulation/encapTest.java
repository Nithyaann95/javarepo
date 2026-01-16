package encapsulation;

public class encapTest 
{
private String name;
private String id;
private int age;


public String getname()
{
	return name;
	
}
public String getid()
{
	return id;
}
public int getage()
{
	return age;
}

public void setname(String name)
{
	this.name=name;
}
public void setid(String id)
{
	this.id=id;
}
public void setage(int age)
{
	this.age=age;
}


public static void main( String args[])
{
	
encapTest et=new encapTest();
et.setname("anu");
et.setid("id 10");
et.setage(28);

System.out.println("name is " + et.getname());
System.out.println("id is " + et.getid());
System.out.println("age is " + et.getage());



}
}

	
