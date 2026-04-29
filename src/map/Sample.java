package map;

import java.util.LinkedHashMap;

public class Sample {
	public static void main(String[] args) {
		String s="java";
		LinkedHashMap<Character, Integer> l= new LinkedHashMap<Character, Integer>();
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			l.put(ch, (l.getOrDefault(ch, 0)+1));
			
		}
		l.forEach((key,value)->
		{
			if(value==1)
				System.out.println(key);
		}
		);
				
    }
		
 }

