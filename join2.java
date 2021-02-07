import java.util.*;
class join2 extends Thread
{
	public static void main (String args [])
	{
			join t=new join();
			t.start();
			//t.join(15000);
			try 
			{
				t.join(1500);
			}
			catch (InterruptedException e)
			{
			}
			for ( int i=0; i<10;i++)
			{
				System.out.println("main thread");
			}
	}
}