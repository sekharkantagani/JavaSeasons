package collections; // Package name (optional)

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;


public class QueuePractice {
    public static void main(String[] args) {
//        Queue<String> q = new ArrayDeque<>();
//        q.add("Sekhar");
//        System.out.println(q);
    	
    	
    	PriorityQueue<Integer> pq= new PriorityQueue<>();
    	
    //	PriorityQueue<Integer> pq= new PriorityQueue<>(Comparator.reverseOrder());
    	
    	pq.add(10);
    	pq.offer(2);
    	pq.offer(4);
    	pq.add(6);
    	System.out.println(pq);
    	
//    	System.out.println(pq.peek());
//    	
//    	System.out.println(pq);
//    	
//    	System.out.println(pq.poll());
//    	System.out.println(pq.poll());bar
//    	System.out.println(pq); 
//    	System.out.println(pq.contains(4));
//    	System.out.println(pq.contains(7));
//    	for(Integer q:pq) {
//    		System.out.println(q);
//    	}
    	
    	
    	
//    	while(!pq.isEmpty()) {
//    		
//    		System.out.println(pq.poll());
//    		
//    		
//    	}
//    	 
//    	System.out.println(pq);
    	
    	
//    	pq.clear();
//    	System.out.println(pq);
    	
    	    	
    	
    }
}
