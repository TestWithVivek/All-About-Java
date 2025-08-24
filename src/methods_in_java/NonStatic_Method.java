package methods_in_java;

public class NonStatic_Method {
	
	
	public static void main(String[] args) {
		
		/*
		 Non static methods are also creates inside the class, and it loads when class loads 
		 
		 To call the non static methods we need to create the object 
		  
		 in single class we can create the number of methods either static or non static but the execution 
		 always start from the main method 
		 
		 */
		
		// This is how we can call the non static methods 
		
		NonStatic_Method nc = new NonStatic_Method();        // object creation 
		
		nc.nonStaticMethod();
		
	}
	
	
	public void nonStaticMethod() {
		
		float a = 20.10f;
		double b = 10.002;
		
		double c = a+b;
		
		System.out.println("The value of C " + c);
		
		
	}

}
