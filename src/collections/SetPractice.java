package collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Set<String> s= new HashSet<String>();
		
		s.add("Sekhar");
		s.add("Kanatagni");
		s.add("Chandra");
		
		
//		for(String n:s) {
//			
//			System.out.println(n);
//		}
//		
		Iterator<String> l= s.iterator();
		
		while(l.hasNext()) {
			
			System.out.println(l.next());
		}
		
		
	}

}
