package com.MouseOverAction;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverActionExamples {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\EclipseWorkspace\\Core\\BrowserDriverFiles " );
		ChromeDriver driver=new ChromeDriver();
	    driver.get("https://login.salesforce.com/");
	    driver.manage().window().maximize();
	    WebElement username=driver.findElement(By.id("username"));
	    username.sendKeys("paddu");
	    
	    WebElement password=driver.findElement(By.id("password"));
	    password.sendKeys("DISPLAYEDMETHOD");
	    
	    Actions action=new Actions(driver);
	    action.moveToElement(password).build().perform();
	}

}
