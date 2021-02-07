class mythread2 extends Thread
{
	Display d;
	String name;
	mythread2(Display d, String name)
	{
		this.d=d;
		this.name=name;
	}
	public void run()
	{
		d.wish(name);
	}

}
