package com.OOPSConcepts;

public class E extends D{
	public void selWebDriver() 
	{
		System.out.println("seleniumRC");
		System.out.println(x+y);
		System.out.println(a+b);
		
	}

	public static void main(String[] args) {
		E obj=new E();
		obj.sellRC();
        obj.selWebDriver();
        obj.SELID();
	}

}
