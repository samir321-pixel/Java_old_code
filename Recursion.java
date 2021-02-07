class Recursion
{
	public static void main (String agrs [])
	{
		String str= "Samir";
		System.out.println("reverse is" +reverseString(str));
	}
		public static String reverseString(String s)
		{
			if(s.length()==0)
				return s;
			return reverseString(s.substring(1))+s.charAt(0);
		}
}
