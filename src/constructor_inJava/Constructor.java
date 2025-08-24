package constructor_inJava;

public class Constructor {
	
	/*
	 Constructor is the block of code smiler to the method in which we can pass the data 
	 
	 It is the special type of method used to initialize the object 
	 
	 Whenever we create the object with new() keyword, at least one constructor is called 
	 
	 
	 Rules to create the Constructor 
	  
	 1. The constructor name should be same as class name 
	 2. The constructor should not contain any return type 
	 
	 Note: 
	 1. If we don't create create constructor, compiler creates the default constructor by its own 
	 2. A single class may have multiple constructor i.e with the name same as class name but the arguments should be different 
	    i.e. Method overloading 
	 
	 */

// here is the constructor 
	
	Constructor(){
		
		System.out.println("This is the constructor without any arguments");
		
	}
	
	public static void main(String[] args) {
		
		Constructor c = new Constructor();   // no need to call constructor using object, once the object creates, it would call automatically 
		
		
		
	}
	
	
}
