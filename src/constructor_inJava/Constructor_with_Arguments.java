package constructor_inJava;

public class Constructor_with_Arguments {
	
	
	// the constructor whicch has arguments are called as constructor with arguments
	
	
	Constructor_with_Arguments(int a, int b){
		
		int c = a+b;
		
		System.out.println(c);
		 
	}
	
	
	public static void main(String[] args) {
		
		Constructor_with_Arguments obj = new Constructor_with_Arguments(25, 30);
		
	}

}
