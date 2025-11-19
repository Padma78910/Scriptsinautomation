package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;




public class DependsOnMethodExample {

	@Test
	public void test1() {
		System.out.println("test 1 iis successful");
		Assert.fail("test2 is successful");
	}
	@Test(dependsOnMethods="test1")
	public void test2() {
		System.out.println("test 2 iis successful");
	}
	@Test(dependsOnMethods="test2")
	public void test3() {
		System.out.println("test 3 iis successful");
	}
}

