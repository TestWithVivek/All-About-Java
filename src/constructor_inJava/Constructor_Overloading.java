package constructor_inJava;

public class Constructor_Overloading {
	
	
	
	// Inside a single class, multiple constructor with the different arguments is called as constructor overloading 
	
	
	Constructor_Overloading(int a, int b){          // constructor1
		
		
		int c = a*b;
		System.out.println(c); 
		
	}
	
	
	Constructor_Overloading(String s, String x){       //constructor2
		
		String d = s.concat(x);
		
		System.out.println(d);
	}
	
	
	Constructor_Overloading(float x , double q){
		
		double f = x-q;
		
		System.out.println(f);
	}

	
	public static void main(String[] args) {
		
		Constructor_Overloading obj = new Constructor_Overloading(22, 44);   // first constructor we called 
		
		Constructor_Overloading obj2 = new Constructor_Overloading("Vivek", "Automation");  // second constructor 
		
		Constructor_Overloading obj3 = new Constructor_Overloading(200f, 20.30); 		// third constructor
		
		
	}
	
}


