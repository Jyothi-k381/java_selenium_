package multipleInheritance;

public class Testing extends Qsp implements Sample,Demo
{
	public static void main(String[] args)
	{
		Testing t = new Testing();
		t.bootcamp();
		t.disp();
		t.print();
		
		}
	public void disp()
	{
		System.out.println("Hello");
	}
	public void print()
	{
		System.out.println("Hii");
	}

}
interface Sample
{
	void disp();
}
interface Demo
{
	void print();
}
class Qsp
{
	void bootcamp()
	{
		System.out.println("Presentation");
	}
}
