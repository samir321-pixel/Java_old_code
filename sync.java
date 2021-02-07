class sync
{
	public static void main (String args [])
	{
		Display2 d=new Display2();
		mythread3 t1=new mythread3(d);
		mythread4 t2=new mythread4(d);
		t1.start();
		t2.start();
	}
}