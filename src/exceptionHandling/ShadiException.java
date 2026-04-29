package exceptionHandling;

public class ShadiException extends Exception
{
	private String msg;

	public ShadiException(String msg) {
		
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}
	
	
	

}
