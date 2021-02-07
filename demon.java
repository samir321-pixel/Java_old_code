class demon extends Thread
{
	public void run()
	{
		if (Thread.currentThread().isDaemon())
		{
			System.out.println("Daemon thread work");
		}
		else
		{
			System.out.println("user thread work");
		}
	}
	public static void main (String args [])
	{
		demon d1=new demon();
		demon d2=new demon();
		demon d3=new demon();
		 
		d1.setDaemon(true);
		d1.start();
		d2.start();
		d3.start();
	}
}