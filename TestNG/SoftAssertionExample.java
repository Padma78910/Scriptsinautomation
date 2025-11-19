package com.TestNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionExample {
	@Test
	public void testSoftAssertion() 
	{
		SoftAssert soft=new SoftAssert();
		
		System.out.println("Soft Assertion test1 is successfull");
		soft.assertEquals("a","b","both are equal");
		System.out.println("Soft Assertion test2 is successfull");
		soft.assertTrue(false,"Assert is fail");
		System.out.println("Soft Assertion test3 is successfull");
		
		
	}

}
