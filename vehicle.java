class vehicle
{
	void run()
	{
		System.out.println("running bike");
	}
}
class bike extends vehicle
{
	void run()
	{
		System.out.println("running bike safe");
	}
	
	public static void main (String args [])
	{
		bike b=new bike();
		b.run();
	}
}

