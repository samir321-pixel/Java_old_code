import java.lang.Thread;
class Threadjoindemo
{
	public static void main (String args []) throws InterruptedException 
	{
		Mythread1 t=new Mythread1();
		t.start();
		t.join(15000);
		for (int i=0; i<5;i++)
		{
			System.out.println("main method");
		}
	}
}
