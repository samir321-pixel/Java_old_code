import java.util.*;
class Listitr
{
	public static void main (String args[])
	{
		LinkedList l=new LinkedList();
		l.add("venky");
		l.add("samir");
		l.add("nand");
		l.add("samir");
		l.add("nag");
		System.out.println(l);
		ListIterator ltr=l.listIterator();
		while (ltr.hasNext())
		{
			String s=(String)ltr.next();
			if (s.equals("venky"))
			{
				ltr.remove();
			}
			else if(s.equals("nag"))
			{
				ltr.add("boka");
			}
			else if(s.equals("nand"))
			{
				ltr.set("chran");
			}
		}
		System.out.println(l);
	}
}