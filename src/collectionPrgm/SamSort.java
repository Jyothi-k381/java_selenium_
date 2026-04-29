package collectionPrgm;

public class SamSort {
public static void main(String[] args) {
	Thursday t=new Thursday(10,"Hello");
}
	}
class Demo 
{
	Demo(int a)
	{
		System.out.println(a);
	}
}
class Sample extends Demo
{
	Sample(String s)
	{
		super(10);
		System.out.println(s);
	}
}
class Thursday extends Sample
{
	Thursday(int a,String s)
	{
		super("Hello");
		System.out.println(a+ " "+s);
	}
}