package collectionPrgm;

import java.util.Vector;

public class smpvec {
	public static void main(String[] args) {
		Vector v=new Vector();
		v.add(10);
		v.add("Hey");
		v.add('A');
		System.out.println(v);
		Vector v1= new Vector();
		v1.add(20.5);
		v1.add("Hey");
		v1.add(13);
		System.out.println(v1);
		v.addAll(1,v1);
		System.out.println(v);
		v.removeAll(v1);
		System.out.println(v);

		
	}

}
