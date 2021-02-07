import java.util.*;
class mycomparator implements Comparator 
{
	public int compare (Object o1, Object o2)
	{
		String s1=(String)o1;
		String s2=o2.toString();
		int l1=s1.length();
		int l2=s2.length();
		if (l1<12)
			return -1;
		else if (l1>l2)
			return 1;
		else 
			return s1.compareTo(s2);
	}
}