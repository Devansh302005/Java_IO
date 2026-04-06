package IO;

import java.util.Scanner;

public class TextScanner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	    
		// int input
//		int intValue;
//		System.out.println("Please Enter any Integer Number....");
//		intValue = sc.nextInt();
//		System.out.println("Entered Integer = " + intValue);
		
		// float input
//		float floatValue;
//		System.out.println("Please Enter any Float Number....");
//		floatValue = sc.nextFloat();
//		System.out.println("Entered Float = " + floatValue);
		
		//doble input
		double lineValue;
		System.out.println("Please Enter any Double Number....");
		lineValue = sc.nextDouble();
		System.out.println("Entered Line = " + lineValue); 
		
		// string input (full line)
		String lineValue1;
		System.out.println("Plese Enter any Single Word....");
		lineValue1 = sc.next();
		System.out.println("Entered Line = " + lineValue1);
		
		// string input (single word)
		String wordValue;
		System.out.println("Please Entre any Single Word....");
		wordValue = sc.next();
		System.out.println("Entered word= " + wordValue);
		
		sc.close();
	}
}
