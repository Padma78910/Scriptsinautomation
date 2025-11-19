package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class parameterTest {
@Test
@Parameters({"username","password"})
	public void loginTest(String user,String pass) {
	System.out.println("username:"+user);
	System.out.println("password:"+pass);
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
	WebElement username=driver.findElement((By.id("email")));
	username.sendKeys(user);
	
	WebElement password=driver.findElement((By.id("pass")));
	password.sendKeys(pass);
	
	
	driver.findElement(By.id("loginbutton")).click();
	
	
	}
}
