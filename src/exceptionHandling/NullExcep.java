package exceptionHandling;

public class NullExcep {
	public static void main(String[] args) {
		NullExcep n=null;
		
			try 
			{
				System.out.println(n.hashCode());
				
			} catch (NullPointerException e) 
			{
				System.out.println("No object created");
				
			}
		
	}

}
