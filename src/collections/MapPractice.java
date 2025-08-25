package collections;

import java.util.Collection;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.Vector;

public class MapPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<String> list= new Vector<>();
		
		Map<Integer, String> m = new Hashtable<>();
		
		m.put(0, "Sekhar");
		m.put(2, "kantagani");	
		m.put(3, "Chandra");
		m.put(3, "Chandra");
		m.put(3, "Chandra");

//		Set<Integer> keys= m.keySet();
//		
//		for(Integer key:keys) {
//			System.out.println(key);
//		}
//
//		Collection<String> values = m.values();
//		
//		for(String value:values) {
//			System.out.println(value);  
//		}
//		
//		System.out.println(m.get(2));
//		
//		for(Integer key:keys) {
//			System.out.println(m.get(key ));
//		}
		
		
		System.out.println(m);
		m.remove(2);
		System.out.println(m);
		
		System.out.println(m.isEmpty());
		System.out.println(m.containsKey(0));
		System.out.println(m.containsValue("hi"));
		
		
	
		
		
		
		m.putIfAbsent(4, "Bavu");
		System.out.println(m);
		
		m.replace(4, "Sandeep");
		System.out.println(m);
		
		Set<Entry<Integer, String>> entries= m.entrySet();
		
		for (Entry<Integer, String> entry : entries) {
			
			Integer key= entry.getKey();
			String value= entry.getValue();
			System.out.println(key);
			System.out.println(key+"---"+value);
			
		}
		
		
		
	}

}
