package com.VisisbilityofAnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisisbilityExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\BrowserDriverFiles\\chromedriver.exe " );
		ChromeDriver driver=new ChromeDriver();
	    driver.get("https://login.salesforce.com/");
	    driver.manage().window().maximize();
	    
	    WebElement userName=driver.findElement(By.id("username"));
	    boolean displayed=userName.isDisplayed();
	    System.out.println(displayed);
	    userName.sendKeys("DISPLAYEDMETHOD");
	    
	    WebElement password=driver.findElement(By.id("password"));
	    boolean enabled=password.isEnabled();
	    System.out.println(enabled);
	    password.sendKeys("DISPLAYEDMETHOD");
	    
	    WebElement remember=driver.findElement(By.id("rememberUn"));
	    boolean selected=password.isSelected();
	    System.out.println(selected);
	    Thread.sleep(3000);
	    remember.click();
	    
	    
	}

}
