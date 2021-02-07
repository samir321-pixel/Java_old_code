class mythread8 extends Thread
{
	A a=new A();
	B b=new B();
	public void m1()
	{
		this.start();
		a.d1(b);
	}
	public void run()
	{
		b.d2(a);	x 
	}
	public static void main (String args [])
	{
		mythread8 t=new mythread8();
		t.m1();
	}
}