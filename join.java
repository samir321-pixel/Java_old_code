import java.util.*;
class join extends Thread
{
	public void run()
	{
		for (int i=0; i<10;i++)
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
	
