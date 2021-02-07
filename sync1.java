class sync1
{
	public static void main (String args [])
	{
		Display5 d1=new Display5();
		//Display5 d2=new Display5();
		mythread5 t1=new mythread5(d1,"samir");
		mythread5 t2=new mythread5(d1, "sam");
		t1.start();
		t2.start();
	}
}
		