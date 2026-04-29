package collectionPrgm;

import java.util.ArrayList;

public class Demowrpcls {
	public static void main(String[] args) {
		ArrayList<Integer> ar=new ArrayList<Integer>();
		ar.add(null);
		ar.add(10);
		ar.add(23);
		ar.add(56);
		ar.add(7);
		System.out.println(ar);
		for(Integer O:ar)
		{
			System.out.println(O);
		}
	}

}
