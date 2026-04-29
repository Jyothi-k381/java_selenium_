package exceptionHandling;

public class ArrayException {
	public static void main(String[] args) {
		System.out.println("Main Starts");
		int[] ar= {2,5,7};
		
		try
		{
			System.out.println(ar[4]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Invalid Index");
		}
		
	}
	

}
