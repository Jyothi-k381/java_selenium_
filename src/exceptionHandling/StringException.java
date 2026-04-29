package exceptionHandling;

public class StringException {
	public static void main(String[] args) {
		System.out.println("Main Starts");
		String s="java";
		try 
		{
			System.out.println(s.charAt(5));
		}
		catch(StringIndexOutOfBoundsException e)
		{
			System.out.println("String index not availabel");
		}
	}

}
