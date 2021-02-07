class Test extends Thread
{
	public void run()
	{
		for (int i=0; i<5; i++)
		{
			System.out.println("Child thread running");
			Thread.sleep(4000);
		}
	}
}
