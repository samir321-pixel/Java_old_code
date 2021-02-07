class thro
{
	static void check(int age, int weight)
	{
		if (age<12 && weight<40)
		{
			throw new ArithmeticException("Student is not ready yet");
		}
		else
		{
			System.out.println("Get entry");
		}
	}
	public static void main (String args [])
	{
		System.out.println("Wlecome");
		check (14, 50);
		System.out.println("welcome");
	}
}