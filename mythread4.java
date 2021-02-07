class mythread4 extends Thread
{
	Display2 d;
	mythread4(Display2 d)
	{
		this.d=d;
	}
	public void run()
	{
		d.displayc();
	}
}
