package methods_in_java;

public class Method_returnType {
	
	
		
		/*
		Every method in java has return type, it is mandatory in Java for all the methods 
		The return type be either primitive like int, float, double etc., or can be Void 
		
		
		Whatever the date return by the method that must be compatible with the return type of the method 
		
		
		 
		
		So the return type we can define by two ways 
		
		Method returns value: If method is returning the value then the return statement must be immediately followed by return value 
		
		Method not returning value: The method that dont return any value, the return statement can be skipped , i.e
		                             the methods with void keyword.
		                             
		                             
		     if method returns the value= return; must be included
		     if method not returns the value = void should contain 
		     
		
		 */
		
	
	
	
	// Method without returning value i.e with void keyword 
	
			private char[] srtingMethod2;


			public void method1() {
				
				System.out.println("This is the method without return type, i.e it has void");
				
			}
			
			
	// Method with return type
			
			
			public int intMethod() {             // the method is returning int 
				
				int a = 10;
				int b = 20;
				int c=a+b;
				
				return c;
			}
			
			
			public String stringMethod() {
				
				
				String s = "Vivek";
				
				return s;
				
				
			}
			
// method return with argument 
			
			public String stringMethod2(String a, String b) {
				
				
				String	 c = a.concat(b);
				
				
				return c;
				
			}
	
			
			public static void main(String[] args) {
				
				Method_returnType mr = new Method_returnType();
				
				System.out.println(mr.intMethod());  // object.methodName
				
				System.out.println(mr.stringMethod());
				
				System.out.println(mr.stringMethod2("Vivek", "QA"));
				
				
				
				
			}
			
}
