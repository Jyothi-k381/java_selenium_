package exceptionHandling;

public class VoterException extends Exception {
	private String msg;

	public VoterException(String msg) {
	
		this.msg = msg;
	}

	public String getMessage() {
		return msg;
	}
	
	
	

}
