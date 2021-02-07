public class sam extends Thread 
{
	public void run()
	{
		System.out.println("runnig thread name is   " +Thread.currentThread().getName());
		System.out.println("Priority is   " +Thread.currentThread().getPriority());
	}
	public static void main (String args [])
	{
		sam s1=new sam();
		sam s2=new sam();
		s1.start();
		s2.start();
		s1.setPriority(Thread.MIN_PRIORITY);
		s2.setPriority(Thread.MAX_PRIORITY);
		Thread.currentThread().setPriority(7);
		System.out.println("current thread priority is   " +Thread.currentThread().getPriority());
		
	}
}
		
		

	