class threadA1
{
	public static void main (String args []) throws InterruptedException
	{
		ThreadB b=new ThreadB();
		b.start();
		synchronized (b)
		{
			System.out.println("main thread trying call wait method"); //1
			b.wait();
			System.out.println("main thread got the notification"); //4
			System.out.println(b.total); //5
		}
	}
}

