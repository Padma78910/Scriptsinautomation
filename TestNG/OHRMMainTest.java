package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OHRMMainTest extends OHRMBaseTest {
@Test
	public void LoginTest() {
	WebElement userName=driver.findElement(By.id("txtUsername"));
	userName.sendKeys("JOSHI");
	WebElement password=driver.findElement(By.id("txtPassword"));
	password.sendKeys("Nandu@7899");
	driver.findElement(By.id("btnLogin")).click();
	driver.findElement(By.id("welcome")).click();
	driver.findElement(By.linkText("Logout")).click();
	//By logoutProperty=By.linkText("Logout");
	//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	//wait.until(ExpectedConditions.visibilityOfElementLocated(logoutProperty));
	//WebElement logout=driver.findElement(logoutProperty);
	//logout.click();
		
	
	
	}
	
}
