package object;

public class Cntwrd {
	public static void main(String[] args) {
		String s="he is good boy";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch==' ')
				count++;
			
		}
		System.out.println(count+1);
	}

}
