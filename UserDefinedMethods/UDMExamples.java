package com.UserDefinedMethods;

public class UDMExamples {
	public void methodname1()
	{
		int a=10;
		int b=90;
		int c=a+b;
		System.out.println(c);
	}
    public void methodname2()
{
    	int a=10;
		int b=90;
		int c=a-b;
		System.out.println(c);

		
	}
	

	public static void main(String[] args) {
		
		UDMExamples u=new UDMExamples();
            u.methodname1();
            u.methodname2();
            u.methodname3();
            
	}
   public void methodname3() 
{
	   int a=10;
		int b=90;
		int c=a*b;
		System.out.println(c);

	}
}
