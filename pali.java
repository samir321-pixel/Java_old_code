import java.util.Scanner;
class pali
{
	public static void main(String args [])
	{
		Scanner sc=new Scanner(System.in);
		int n;
		int m;
		int l;
		System.out.println("Enter first digit");
		n=sc.nextInt();
		System.out.println("Enter second digit");
		m=sc.nextInt();
		System.out.println("Enter third digit");
		l=sc.nextInt();
		System.out.println("Complete number is: "+n+""+m+""+l);
		
		if (n==l)
		{
			System.out.println("Enter number is palidrome");
		}
		else
		{
			System.out.println("it is not palidrome");
		}
	}
}


