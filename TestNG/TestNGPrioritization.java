package com.TestNG;

import org.testng.annotations.Test;

public class TestNGPrioritization {
	

	
	@Test(priority=1)
		public void deleteemployee() {
			System.out.println("delete employee");

		}
		@Test(priority=2)
		public void selectemployee() {
			System.out.println("select employee");

		}
		@Test(priority=3)
		public void updateemployee() {
			System.out.println("update employee");

		}
		@Test(priority=4)
		public void editemployee() {
			System.out.println("edit employee");

		}
		@Test(priority=5)

		public void addemployee() {
			System.out.println("add employee");

		}
	


}
