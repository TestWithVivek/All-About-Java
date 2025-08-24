package oops_in_Java;

public class B_MultiLevel_Inheritance {
	
	
	public static void main(String[] args) {
		
		Child2 c = new Child2();
		
		c.childMethod1();
		c.childMethod2(); 
		c.parentMethod();
	}
	
	public void parentMethod() {
		
		System.out.println("This is the Parent Class");
	}

}


class Child1 extends B_MultiLevel_Inheritance {
	
	public void childMethod1() {
		
		System.out.println("This is the Child1 Class");
	}
}


class Child2 extends Child1 {
	
	public void childMethod2() {
		
		System.out.println("This is the Child2 Class");
	}

	
}



