package java_programs;

public class Reverse_Number {
	
	
	
	public static void main(String[] args) {
		
		int number = 3333;
		
		int reverse = 0;
		
		 
		while(number !=0) { 
			
			int digit = number%10;   
			
			reverse = reverse+digit;  
			
			number = number/10;        
			
			
			
		}
		
		System.out.println(reverse);
	}

}
