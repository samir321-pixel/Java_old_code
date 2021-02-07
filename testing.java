import java.util.Scanner;
class testing
{
	public static void main (String args [])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a number to check");
		int n=sc.nextInt();
		int temp=0;
		System.out.println("Enter number is " +n);
		for (int i=2; i<=n-1; i++)
		{
			if(n%i==0)
			{
				temp=temp+1;
			}
		}
		if(temp>0)
		{
			System.out.println("Not prime");
		}
		else
		{
			System.out.println("prime");
		}
	}
}
		