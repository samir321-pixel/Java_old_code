import java.util.Scanner;
class asec
{
	public static void main (String args [])
	{
		int temp, n;
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter your array size");
		n=sc.nextInt();
		int a[]=new int [n];
		System.out.println("ENter your elemnts");
		for (int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("ENtered elements are");
		for (int i=0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
		for (int i=0; i<a.length; i++)
		{
			for (int j=i+1; j<a.length; j++)
			{
				if (a[i]>a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("Array in increasing order");
		for (int i=0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
	}
}
	