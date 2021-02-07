class ThreadB extends Thread
{
	int total=0;
	public void run()
	{
		synchronized (this) 
		{
			System.out.println("child thread starts calculation "); ////2
			for (int i=1 ; i<=100;  i++)
			{
				total=total + i;
			}
			System.out.println("child thread want to give notification"); //3
			this.notify(); 
		}
	}
}