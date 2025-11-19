package com.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {
	
	@Test
	public void test() {
		System.out.println("this is my first test case ");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("this test case will execute before method");
		
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("this test case will execute after method");
		
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("this test case will execute before class");
		
	}
	@AfterClass
	public void afterClass() {
		System.out.println("this test case will execute after class");
		
	}
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("this test case will execute before suite");
		
	}
	@AfterSuite
	public void afterSuite() {
		System.out.println("this test case will execute after suite");
		
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("this test case will execute before test");
		
	}
	@AfterTest
	public void afterTest() {
		System.out.println("this test case will execute after Test");
		
	}
	
	

}
