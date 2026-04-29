package collectionPrgm;
import java.util.LinkedList;
public class samlink {
	public static void main(String[] args) {
		LinkedList l=new LinkedList();
		l.add(10);
		l.add("Bye");
		l.add(10);
		l.add(null);
		l.add(1,12);
		System.out.println(l);
		System.out.println(l.peek());
		System.out.println(l.get(2));
		System.out.println(l.poll());
		System.out.println(l);
		
		
	}

}
