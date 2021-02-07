class hash
{
	static void checkedage(int age)
	{
		if (age<18)
		{
			throw new ArithmeticException("Access denied kya bat hai hahahahahahahahahah");
		}
		else
		{
			System.out.println("Congo");
		}
	}
	public static void main (String args [])
	{
		checkedage(12);
	}
}