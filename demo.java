class demo extends Thread
{
	public void run()
	{
		for(int i=0; i<5; i++)
		{
			System.out.println("Child thread");
			try
			{
				Thread.sleep(2000);
			}
			catch(InterruptedException e)
			{
			}
			
		}
	}
}
class join
{
	public static void main (String args [])
	{
		demo d=new demo();
		d.Start();
		d.Join();
		
		for (int i=0; i<5; i++)
		{
			System.out.println("Child thread");
		}
	}
}


		