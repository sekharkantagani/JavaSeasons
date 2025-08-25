package variables;

public class Hello {
	
	public static void main(String[] args) {
		System.out.println("Hello Java");  // Fixed typo
		m1();  // Calling the m1 method
		
		Hello h= new Hello();
		
		h.m2();	
	}

	public static void m1() {  // Added parentheses
		int i = 25;
		System.out.println(i);
	}
	public int m2() {
		int k=25;
		System.out.println(k);
		return k;
	}
	
			
			
			
			
	
}
