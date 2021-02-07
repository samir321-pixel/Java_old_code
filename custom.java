class custom extends Exception
{
	public static void main (String args [])
	{
		int age= Integer.parseInt(args [0]);
		if (age>60)
		{
			throw new youngException("plz wait some more time");
		}
		else if (age<18)
		{
			throw new oldException("your age already crossed");
		}
		else
		{
			System.out.println("congo");
		}
	}
}