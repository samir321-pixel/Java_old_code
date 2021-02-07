import java.util.*;
class LinkedHashset
{
	public static void main (String args[])
	{
		LinkedHashSet h=new LinkedHashSet();
		h.add("venky");
		h.add("samir");
		h.add("nand");
		h.add("samir");
		h.add("nag");
		System.out.println(h.add("nag"));
		System.out.println(h);
	}
}