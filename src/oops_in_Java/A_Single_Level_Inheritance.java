package oops_in_Java;


public class A_Single_Level_Inheritance {
	
 public static void main(String[] args) {
		 
		 Child c = new Child();
		 c.parent();
		 c.child(); 
		 
	 }
	
 public void parent() {
	 
	 System.out.println("This is the parent class ");
	 
 }

}



 class Child extends A_Single_Level_Inheritance{
	 
	 
	 public void child() {
		 
		 System.out.println("This it the Child class");
		 
	 
	 }	 
	 
	
	 
	 
	}
 
 
 


