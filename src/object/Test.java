package object;

public class Test {
	public static void main(String[] args) {
		Test t = new Test();
		Test t1 = t;
		System.out.println(t.equals(t1));
	}
	public boolean equals()
	{
		return false;
		
	}

}
