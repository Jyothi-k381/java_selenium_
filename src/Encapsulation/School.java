package Encapsulation;

public class School {
	private int marks;

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		if (marks>0 && marks<=100)
		this.marks = marks;
		else
			System.out.println("Invalid marks");
	}
	

}
