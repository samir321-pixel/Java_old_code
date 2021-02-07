class A
{
	public synchronized void d1(B b)
	{
		System.out.println("thread1 starts executions of d1 method");
		try 
		{
			Thread.sleep(5000);
		}
		catch (InterruptedException e)
		{}
		System.out.println("thread trying to call last method");
		b.last();
	}
	public synchronized void last()
	{
		System.out.println("inside a last method");
	}
}