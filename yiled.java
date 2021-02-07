class yield 
{
	public static void main (String args [])
	{
		demo d=new demo();
		d.start();
		for (int i=0; i<5; i++)
		{
			System.out.println("Child thread");
		}
	}
}