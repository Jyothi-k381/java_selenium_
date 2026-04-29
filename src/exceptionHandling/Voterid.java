package exceptionHandling;

public class Voterid {
 static void vote(int age) throws VoterException
 {
	 if(age>=18)
	 {
		 System.out.println("Elligble");
	 }
	 else
	 {
		 throw new VoterException("Not Eligible");
	 }
 }
 public static void main(String[] args)
 {
	 try 
	 {
		 vote(16);
	 }
	 catch(Exception e)
	 {
		System.out.println(e.getMessage()); 
	 }
 }
}

 
 
 