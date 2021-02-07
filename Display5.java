class Display5
{
	public void wish (String name)
	{
		synchronized (this)
		{
			for (int i=0 ; i<2 ; i++)
			{
					System.out.print("good morning mam");
					try
					{
						Thread.sleep(2000);
					}
					catch (InterruptedException e)
					{}
					System.out.println(name);
			}
		}
	}
}