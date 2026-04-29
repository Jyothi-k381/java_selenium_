package reverse;

public class ReverseSentence {
	static String  reverse(String s)
	{
		String rev="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			rev=ch+rev;
			
		}
		return rev;
		
	}
	static void reverseword(String s)
	{
		String[] ar=s.split(" ");
		for(int i=ar.length-1;i>=0;i--)
		{
			String str=ar[i];
			 
			
				System.out.print(reverse(str)+ " ");
		}
	}
	public static void main(String[] args) {
		String s="He is Boy";
		reverseword(s);
	}

}
