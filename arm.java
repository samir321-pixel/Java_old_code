import java.util.Scanner;

class arm
{
	public static void main (String args [])
	{
		int n=153;
		int t1=n;
		int length=0;
		while (t1!=0)
		{
			t1=t1/10;
			length=length+1;
		}
		int t2=n;
		while (t2 !=0)
		{	
			int mul=1;
			int rem=t2%10;
			for (int i=1;i<=length;i++)
			{
				mul=mul*rem;
			}
		}
		
		
}
}
