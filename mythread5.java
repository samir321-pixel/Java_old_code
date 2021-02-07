class mythread5 extends Thread
{
	Display5 d;
	String name;
	
	mythread5 (Display5 d, String name)
	{
		this.d=d;
		this.name=name;
	}
	public void run()
	{
		d.wish(name);
	}
}