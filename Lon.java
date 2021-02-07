package demo;
import java.util.*;


public class Lon
{
	String name = "javaconceptoftheday";
	char [] charArray=name.toCharArray();
	String longer=null;
	int  longerlenght=0;
	LinkedHashMap <Character, Integer> l=new LinkedHashMap<Character, Integer>();
	for (int i=0;i<charArray.length();i++)
	{
		char ch=charArray[i];
		if (!l.containsKey(ch))
		{
			l.put(ch, i);
		}
		else
		{
			i=l.get(ch);
			l.clear();
		}
		if (l.size()>longerlenght)
		{
			longerlenght=l.size();
			longer=l.keySet().toString();
		}
	}
	System.out.println("input string: "+name);
	System.out.println("Longest substring: "+longer);
	System.out.println("longest string length is: "+longerlength);
}
}
