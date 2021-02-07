import java.util.Scanner;

class ins
{
	public static void main (String args [])
	{
		Scanner sc=new Scanner(System.in);
		int sum=0;
		int max=0;
		int min=0;
		int temp=0;
		System.out.println("Enter your array size");
		int n= sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter your arrays number");
		for (int i=0; i<n; i++)
		{
			a[i]=sc.nextInt();
			sum=sum+a[i];
		}
		for (int i=0; i<n;i++)
		{
		System.out.print(a[i]+ " " );
		}
		System.out.println(+sum);
		
		for (int i=0;i<n;i++)
		{
			if (a[i]>max)
			{
				max=a[i];
			}
			else
			{
				min=a[i];
			}
		}

			
		System.out.println("Biggest number is: "+max);
		//System.out.println("Smallest number is: "+min);
	}
}
