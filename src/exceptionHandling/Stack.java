package exceptionHandling;

public class Stack {
	static void disp1()
	{
		int n=10/0;
		System.out.println(n);
	}
	static void disp2()
	{
		disp1();
	}
	static void disp3()
	{
		disp2();
	}
	public static void main(String[] args) 
	{
		System.out.println("starts");
		
		try {
			disp3();
		} catch (ArithmeticException e) {
			
			e.printStackTrace();
		}	
		System.out.println("Ends");
	}

}
