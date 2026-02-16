package tree;

import java.util.Iterator;
import java.util.TreeSet;

public class TestTreeSEt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Integer>ts = new TreeSet<Integer>();
		ts.add(10);
		ts.add(29);
		ts.add(576);
		ts.add(50);
		ts.add(12);
		ts.add(29);
		
		Iterator<Integer>itr = ts.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
