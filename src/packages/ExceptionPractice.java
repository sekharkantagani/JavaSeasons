package packages;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionPractice {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("k");
		
		System.out.println("Hi");
		
		Thread.sleep(0);
		
		try {
			new FileInputStream("C:\\FLM5th DEC\\Text.txt");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		

	}

}
