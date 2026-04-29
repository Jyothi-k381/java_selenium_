package object;

public class Testing {
	public static void main(String[] args) {
		String s="He is boy";
		String[] ar=s.split(" ");
		for(int i=ar.length-1;i>=0;i--)
		{
			System.out.println(ar[i]+ " ");
		}
	}

}
