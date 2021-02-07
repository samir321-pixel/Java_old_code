public class mythread3 extends Thread
{
	Display2 d;
	mythread3(Display2 d)
	{
		this.d=d;;
	}
	public void run()
	{
		d.displayn();
	}
}

