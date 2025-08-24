package methods_in_java;

public class Method_Overloading {
	
	
	public static void main(String[] args) {
		
		/*
		
		Method overloading means in the same class creating the same method with different argument 
		
		When we call method, we can differentiate it based on the arguments 
 
		 */
		Method_Overloading d = new Method_Overloading();
		
		
		
		d.Testing(10, 20, 30);
		d.Testing("Vivek", 20);
		d.Testing();
		
	}
	
	public void Testing(int a , int b, int c) {
		
		System.out.println(a+b+c);
		
	}
	
	
	public void Testing(String s, int x) {
		
		System.out.println(s+x);
		
		
	}
	
	
	public void Testing() {
		
		System.out.println("This is the method with no arguments");
	}
	

}
