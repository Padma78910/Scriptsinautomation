package com.Locators;

//import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
         //id locator 1 example
		//method 1
		//driver.findElement(By.id("email")).sendKeys("ChikkyBeta");
		
		//method 2 is important
		//WebElement userName=driver.findElement(By.id("email"));
		//userName.sendKeys("testingTools");
		
		//method 3 is used in cucumber framework
//		
//		 //String userNameTestData="selenium"; By userName=By.id("email"); WebElement
//		  user=driver.findElement(userName); user.sendKeys(userNameTestData);
//		 
//		 WebElement password=driver.findElement(By.id("pass"));
//		 password.sendKeys("ChikkyBeta");
		
		 //name locators 2 Examples
//		 WebElement userName=driver.findElement(By.name("email"));
//		 userName.sendKeys("ChikkyBeta");
//		 
//		 WebElement password=driver.findElement(By.name("pass"));
//		 password.sendKeys("ChikkyBeta");
//		 WebElement login=driver.findElement(By.name("login"));
//		 login.click();
		
		//className locators 3 Examples
		
//		 WebElement userName=driver.findElement(By.className("inputtext"));
//		 userName.sendKeys("Chikky3567");
//		 
//		 WebElement password=driver.findElement(By.className("inputtext"));
//		 password.sendKeys("Chikky");
//		
		 
		 //Linktext locators 4 Examples
		 
		//WebElement link=driver.findElement(By.linkText("Forgotten password?"));
//		 link.click();
		
		//driver.findElement(By.partialLinkText("Forgotten password?")).click();
		
		
		//TagName locators 5 Examples(to print list of tags present in an application we use tagName locator)
		//List<WebElement>links=driver.findElements(By.tagName("a"));
		 //sSystem.out.println(links.size());
		 
		 
		 //xpath locators 6 Examples
		  
//		 WebElement email=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input"));
//		 email.sendKeys("venky");
		 
		 //CSS Selectors locators 7 Examples
//		 WebElement css=driver.findElement(By.cssSelector("#email"));
//		 css.sendKeys("venkyjessey");
		 WebElement selector=driver.findElement(By.cssSelector("input[id='email']"));
		 selector.sendKeys("aaaaaaaaaaaaaanjikhuhvfuihigfiuj");
		 }
       
}
