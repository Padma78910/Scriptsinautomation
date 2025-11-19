package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionExample {
	
	@Test
	
	public void testHardAssertion() {
		System.out.println("Hard Assertion Test1 is successfull");
		Assert.assertEquals("a","b", "Both are not equal");
		
		System.out.println("Hard Assertion Test2 is successfull");

	}

}
