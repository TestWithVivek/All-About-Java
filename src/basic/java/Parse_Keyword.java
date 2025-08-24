package basic.java;

public class Parse_Keyword {
	
	private static final int IntegerParse = 0;

	public static void main(String[] args) {
		
		
		String s = "100";
		 
		int a = 10;
		
		// if I want to convert this String 100 into the number then we use parse keyword.
		
		int num = Integer.parseInt(s);
		
		float f = Float.parseFloat(s);
		
		double d = Double.parseDouble(s);
		
		System.out.println(s);
		
		
		//now its converted to the in we can use it as number
		
		int c = num+a;
		
		System.out.println(c);
		
	
		
	}
	

}
