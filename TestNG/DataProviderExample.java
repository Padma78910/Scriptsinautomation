package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample {
@DataProvider(name="loginData")
public Object[][] getdata(){
	return new Object[][] {
		
		
		{"JOSHI", "Laddu"},
		{"Laddu","Nandu@7899"},
		{"Laddu", "Jamoon"},
		{"JOSHI","Nandu@7899"}
		
		
	};
	
}
	@Test

	public void loginData(String username,String password) 
	{
		System.out.println("Username:"+username+" "+"Password:"+password);
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
		
		
		WebElement userName=driver.findElement(By.id("email"));
		userName.sendKeys(username);
		WebElement Password=driver.findElement(By.id("pass"));
		Password.sendKeys(password);
		
		driver.findElement(By.name("login")).click();
		
		
	}
	
	
}
