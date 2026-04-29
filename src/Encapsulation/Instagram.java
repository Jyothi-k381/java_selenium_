package Encapsulation;

class Instagram 
{
	private String pwd;

	public String getPwd() 
	{
		return pwd;
	}

	public void setPwd(String pwd) 
	{
		if(pwd.length()==6)
		this.pwd = pwd;
		else
		System.out.println("Invalid pwd");
	}
	

}
