package bubbleSort;

public class Largest {
	public static int largestDigit(int num)
	{
		int n=Math.abs(num);
		int large=Integer.MIN_VALUE;
		while(n!=0)
		{
			int rem=n%10;
			if(rem>large)
				large=rem;
			n=n/10;
		}
		return large;
	}
	public static void main(String[] args) {
		int num=largestDigit(-698);
		System.out.println(num);
	}

}
