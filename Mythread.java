class Mythread implements Runnable 
{
	public void run()
	{
		System.out.println("thread is running");
	}
	public static void main (String args [])
	{
		Mythread m=new Mythread();
		Thread t=new Thread(m);
		t.start();
	}
}
