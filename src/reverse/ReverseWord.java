package reverse;
public class ReverseWord {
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
	static void reverseword(String s,int pos)
	{
		String[] ar=s.split(" ");
		for(int i=0;i<ar.length;i++)
		{
			String str=ar[i];
			if(pos-1==i) 
			{
				System.out.print(reverse(str)+ " ");
			}
			else
			{
				System.out.print(str+ " ");
			}
		}
	}
	public static void main(String[] args) {
		String s="He is Boy";
		reverseword(s,2);
	}

}
