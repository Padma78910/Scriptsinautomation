package com.TestNG;

import org.testng.annotations.Test;

public class groupingTest {
@Test(groups="sanity")
	public void test1() {
		System.out.println("sanity test is successful");
	}
@Test(groups="regression")
public void test2() {
	System.out.println("regression test is successful");
}

@Test(groups="sanity,regression")
public void test3() {
	System.out.println("sanity and regression test is successful");
}
}
