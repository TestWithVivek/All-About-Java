package methods_in_java;

public class Method_With_Arguments {
	
	
	public static void main(String[] args) {
		
		Method_With_Arguments m = new Method_With_Arguments();
		
		m.m1(10, 250);
		
		m2("Vivek", "QA");
		
		
	} 
	
	
	
	public void m1(int a, int b) {       // here we have declared the variables i.e. method is with arguments 
		
		System.out.println(a+b);
		
	}
	
	
	public static void m2(String s, String x) {
		
	System.out.println(s);
		
	System.out.println(s.concat(x));	
		
		
		
	}

}
