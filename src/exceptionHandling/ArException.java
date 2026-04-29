package exceptionHandling;

public class ArException {
public static void main(String[] args) {
	System.out.println("Main Starts");
	
	try {
		int a=10/0;
		System.out.println(a);
	}
	catch(ArithmeticException e)
	{
		System.out.println("Invalid Dinominator");
	}
	System.out.println("Main Ends");
}
}
