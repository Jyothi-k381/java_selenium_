package Encapsulation;

public class Student {
	public static void main(String[] args) {
		School s = new School();
		s.setMarks(89);
		int x=s.getMarks();
		System.out.println(x);
		
	}

}
