import java.util.*;

class hashmap2
{
	public static void main (String args [])
	{
		HashMap <Integer , String> h=new HashMap <Integer, String>();
		h.put(11, "sam");
		h.put(12, "samr");
		h.put(55, "sa");
		System.out.println (h);
		Set s=h.entrySet();
		Iterator itr= s.iterator();
		while (itr.hasNext())
		{
			System.out.println(itr.next());
		}
	}
}
