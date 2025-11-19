package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class OHRMBaseTest {
	
	public static WebDriver driver;
	String apllicationURLAddress="http://127.0.0.1/orangehrm-\r\n+4.2.0.1/symfony/web/index.php/auth/login";

@BeforeMethod
	public void applicationLaunch() {
		
		driver=new ChromeDriver();
		driver.get(apllicationURLAddress);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		
}
@AfterMethod
	public void applicationClose() {
		//driver.close();
		
		
	}

}