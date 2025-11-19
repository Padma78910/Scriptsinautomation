package com.OOPSConcepts;

public class MethodOvveride1 {
	public void add(int a,int b)
	{
		System.out.println(a+b);
	}


	public static void main(String[] args) {
		
		MethodOvveride1 obj=new MethodOvveride1();
		obj.add(10,20);
	}

}
