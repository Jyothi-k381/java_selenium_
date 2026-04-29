package reverse;

public class UpperCase {
	static void reverseword(String s)
	{
		String[] ar=s.split(" ");
		for(int i=ar.length-1;i>=0;i--)
		{
			String str=ar[i];
			
		str=str.toLowerCase();
			
			String temp=((char)(str.charAt(0)-32))+str.substring(1);
			System.out.print(temp+" ");
				
		}
	}
	public static void main(String[] args) {
		String s="He is Boy";
		reverseword(s);
	}

}
