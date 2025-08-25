package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorPractice {
	
	
	public static void main(String[] args) {
		
		
List<String> al=new ArrayList<String>();
		
		System.out.println(al.size());
		
		al.add("Sekhar");
		al.add("Kantagani");
		al.add("Chandu");
		al.add("Chandra");
		al.add("Sandeep");
		
		for(String l:al) {
			
			System.out.println(l);
			
		}
		System.out.println();
		
		//Using Iterator 
		
		Iterator<String> it=al.iterator();
		while(it.hasNext()) {
			
			System.out.println(it.next());
		}
		
		
		
		
		
		
		
		
		
	}

}
