package com.UserDefinedMethods;

public class JavaAccessModifierExample {
	public void addition()
	{
		int a=10;
		int b=90;
		int c=a+b;
		System.out.println("the addition value of a is "+c);
	}
    public void substraction()
{
    	int a=10;
		int b=90;
		int c=a-b;
		System.out.println("the value of substraction is"+c);

		
	}

	public static void main(String[] args) {
		JavaAccessModifierExample u=new JavaAccessModifierExample();
        u.addition();
        u.substraction();
        u.multiplication();
	}
	public void multiplication()
	{
	    	int a=10;
			int b=90;
			int c=a*b;
			System.out.println("the value of multiplication is"+c);
	}
}
