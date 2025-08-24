package methods_in_java;

public class Static_Method {
	
	public static void main(String[] args) {
		
		
		// There are two types of User defined methods we have 1. Static 2. Non static
		
		// we can call the static method by two ways 
		
		staticMethod();                     // by method name 
		 
		Static_Method.staticMethod();       // by ClassName.MethodName();
		
	} 
	
	public static void staticMethod() {
		
		/*
		Static method we create inside the classs and it loads when class loads, it has static keyword 
		
		we can call it by method name or className.methodName();
		 */
		
		int a =100;
		
		int b=200;
		
		int c = a*b;
		
		System.out.println("The value of c is " + c);
		
		
	}
	
	
	
	

}
