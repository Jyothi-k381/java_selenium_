package string;

public class Toggle {
 public static void main(String[] args) {
	String s="jAVa";
	String tog="";
	for(int i=0;i<s.length();i++)
	{
		char ch=s.charAt(i);
		if(ch>=65 && ch<=90)
		{
			tog=tog+(char)(ch+32);
		}
		else if(ch>=97 && ch<=122)
		{
			tog=tog+(char)(ch-32);
		}
	}
		System.out.println(tog);
}
	
}
