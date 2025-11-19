package com.Windows;

import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowsExamples {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
	    driver.get("https://gmail.com/");
	    driver.manage().window().maximize();

	}

}
