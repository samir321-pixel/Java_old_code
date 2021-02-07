import java.lang.Thread;
class sleep
{
	public static void main (String args []) throws InterruptedException
	{
		for (int i=0; i<4 ;i++)
		{
			System.out.println("Print=   " +i);
			Thread.sleep(3021);
		}
	}
}
