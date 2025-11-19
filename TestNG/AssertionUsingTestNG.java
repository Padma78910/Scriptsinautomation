package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionUsingTestNG {
	
	int expected=5;
	int actual=2;
	
	@Test
	public void assertiontest() {
		
		//Assert.assertEquals(expected,actual,"Both are equal");
	   //Assert.assertNotEquals(expected,actual,"Both are equal");
		Assert.assertTrue(expected>2, "condition is true");
	}
	
	

}
