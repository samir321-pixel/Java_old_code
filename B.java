class B
{
	public synchronized void d2 (A a)
	{
		System.out.println("starts execution of d2 method");
		{
			try
			{
				Thread.sleep(8000);
			}
			catch (InterruptedException e)
			{
				
			}
			System.out.println("Thread 2 trying to call a last method");
			a.last();
		}
		public synchronized void last()
		{
			System.out.println("inside b last method");
		}
	}
}
