class SynchronizedDemo 
{
	public static void main (String args [])
	{
		mythread2 t1=new mythread2(d1, "dhoni");		Display d1= new Display();
		mythread2 t2=new mythread2(d1, "yuvrajj");
		t1.start();
		t2.start();
	}
}