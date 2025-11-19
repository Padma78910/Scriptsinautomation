package com.TestNG;

import org.testng.annotations.Test;

public class TestNGEnanbled {
	@Test(enabled=false)
	public void deleteemployee() {
		System.out.println("delete employee");

	}
	@Test
	public void selectemployee() {
		System.out.println("select employee");

	}
	@Test
	public void updateemployee() {
		System.out.println("update employee");

	}
	@Test(enabled=false)
	public void editemployee() {
		System.out.println("edit employee");

	}
	@Test(enabled=false)

	public void addemployee() {
		System.out.println("add employee");

	}
}
