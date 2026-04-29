package collectionPrgm;

import java.util.ArrayList;

public class SmpArLst {
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add("Hello");
		a.add(30.5);
		System.out.println(a);
		ArrayList a1= new ArrayList();
		a1.add(11);
		a1.add(30.5);
		a1.add(12);
		System.out.println(a1);
		a.addAll(1,a1);
		System.out.println(a);
		a.removeAll(a1);
		System.out.println(a);

		
	
	}

}
