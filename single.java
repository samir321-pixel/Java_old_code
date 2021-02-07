
public class single 
{
	void eat()
	{
		System.out.println("Eating");
	}
}

class single2 extends single
{
	void run()
	{
		System.out.println("Runnig");
	}
}
class single3 extends single2
{
	void bark()
	{
		System.out.println("Barking");
	}
	public static void main (String args [])
	{
		single3 s= new single2();
		s.run();
		s.bark();
		s.eat();
	}
}
