package java_programs;

import java.util.Scanner;

public class Palindrom_Number {

	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number");
		
		int num = sc.nextInt();
		
		 
		int original=num;
		int rev=0;
		
		 while(num !=0) {
			
			int digit = num%10; 
			
			 rev = rev*10+digit;
			
			num = num/10;
			
			
			
		}
		
		
		System.out.println("The reverse number is " + rev );
		
		
		
		
	
	
	if(original==rev) {
		
		System.out.println("The given number is Palindrom number");
	}else {
		
		System.out.println("The given number is not Palindrom number");
	}
	
}
	
}
