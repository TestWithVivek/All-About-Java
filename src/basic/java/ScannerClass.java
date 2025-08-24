package basic.java;

import java.util.Scanner;

public class ScannerClass {
	
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);   // it belongs to java.util package 
		
		System.out.println("Enter the value");   // here we take input from user 
		 
		int a = sc.nextInt();
		
		System.out.println("The input given by user is " + a);
	
			
	}
	
	
	

}
