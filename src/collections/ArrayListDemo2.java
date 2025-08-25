package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo2 {
	
	public static void main(String[] args) {
		
		List<String> al=new ArrayList<String>();
		
		System.out.println(al.size());
		
		al.add("Sekhar");
		al.add("Kantagani");
		al.add("Chandu");
		al.add("Chandra");
		al.add("Sandeep");
		//al.add(7659933908L);
		al.add("Bavu");
		al.add(2,"Bavu");
		
		System.out.println(al);
		System.out.println(al.get(2));
		System.out.println(al.size());
		
	//String[] student= new String[5];
		
		for(int i=0;i<al.size(); i++) {
			System.out.println(al.get(i));
		}
		
		System.out.println();
		
		
		for(String i:al) {
			System.out.println(i);
		}
	
	 
		
		
		
		
	}
	

}
