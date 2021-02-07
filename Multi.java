class Multi extends Thread
{
	public void run()
	{
		System.out.println("I m running");
	}
	public static void main (String args [])
	{
		Multi m=new Multi();
		m.start();
	}
}
