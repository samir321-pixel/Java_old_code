import java.util.Scanner;
import java.util.*;
class prime
{
	public static void main(String [] args)
	{
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		n=sc.nextInt();
		int a[]= new int[n];
		System.out.println("Enter the elements in array");
		for (int i=0; i<a.length; i++)
		{
			a[i]=sc.nextInt();
			//sum=sum+a[i];
		}
		System.out.println("Entered elements are ");
		{
			for (int i=0; i<a.length; i++)
			{
				System.out.println(a[i] + " ");
			}
		}
		int max=a[0];
		int min=a[0];
		for (int i=1; i<a.length; i++)
		{
			if (max<a[i])
			{
				max=a[i];
			}
			if (min >a[i])
			{
				min=a[i];
			}
			
		}
		System.out.println("largest is " +max);
		System.out.println("minimum is " +min);
	}
	
}