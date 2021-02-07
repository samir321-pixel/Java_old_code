import java.util.*;
class Hashset
{
	public static void main (String args[])
	{
		HashSet h=new HashSet();
		h.add("venky");
		h.add("samir");
		h.add("nand");
		h.add("samir");
		h.add("nag");
		System.out.println(h.add("nag"));
		System.out.println(h);
	}
}