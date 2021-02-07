import java.util.Scanner;
class larg
{
	public static void main (String args [])
	{
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("Enter the size of your array");
		n=sc.nextInt();
		int a[]=new int [n];
		System.out.println("Enter your elements");
		for (int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter elemnts are: ");
		for (int i=0; i<a.length; i++)
		{
			System.out.println(+a[i]);
		}
		int max1=a[0];
		int max2=a[0];
		for ( int i=1; i <a.length; i++)
		{
			if (max1<a[i])
			{
				max2=max1;
				max1=a[i];
			}
			 else if ( max2<a[i])
			{
				max2=a[i];
			}
		}
		System.out.println("max number is" +max1);
	System.out.println("second max numver is" +max2);
	}
}
