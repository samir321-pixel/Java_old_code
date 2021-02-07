import java.util.*;
class comparator
{
	public static void main (String args[])
	{
		TreeSet t=new TreeSet(new mycomparator());
		t.add("raja");
		t.add(new StringBuffer("ABC"));
		t.add(new StringBuffer("chintu"));
		t.add("samir");
		t.add("samiksha");
		t.add("nand");
		System.out.println(t);
	}
}