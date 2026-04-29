package exceptionHandling;

public class ShadiDotCom {
	
	static void login(int age) throws ShadiException
	{
		if(age>=21 && age<=45)
		{
			System.out.println("Happy Life");
		}
		else if(age<21)
		{
			throw new ShadiException("Childduuu");
		}
		else 
		{
			throw new ShadiException("try in next life");

		}
	}
	
	public static void main(String[] args) 
	{
		try {
			login(90);
		} catch (ShadiException e) {
			
			System.out.println(e.getMsg());
		}
		
	}

}
