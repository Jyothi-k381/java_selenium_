package object;

public class CountSpace {
	public static void main(String[] args) {
		String s="He is boy";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
		     char ch=s.charAt(i);
		     if(ch==' ')
		    	 count++;
		}
		System.out.println(count);
	}

}
