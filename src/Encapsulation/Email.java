package Encapsulation;

public class Email {
	private String email_id;

	public String getEmail_id() {
		return email_id;
	}

	public void setEmail_id(String email_id) {
		if (email_id.contains("@"))
		this.email_id = email_id;
		else
			System.out.println("Invalid pwd");
	}
	

}
