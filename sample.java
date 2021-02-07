class sample
{
	public static void main(String args [])
	{
		try
		{
			System.out.println(10/0);
		}
		catch (FileNotFoundException e)
		{
		}
		
		catch (ArithmeticException e)
		{
		}
	}
}