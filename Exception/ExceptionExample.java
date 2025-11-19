package com.Exception;

public class ExceptionExample {

	public static void main(String[] args) {
		int a=9;
		int b=5;
		int c;
		try {
	
		c=a/b;
		}
		catch(ArithmeticException ae)
		{
			System.out.println(ae.toString());
		}
		System.out.println("program excuted");
	}
  //finally
	  
  
}
