package com.Editbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExamples {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\BrowserDriverFiles\\chromedriver.exe " );
		ChromeDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    driver.manage().window().maximize();
	    
	    
	    WebElement userName=driver.findElement(By.id("email"));
	    userName.sendKeys("livetech");
	    
//	    Thread.sleep(3000);
//	    userName.clear();
//	    Thread.sleep(3000);
//	    userName.sendKeys("Testing");
//	    
	    WebElement password=driver.findElement(By.id("pass"));
	    password.sendKeys("Instituyte");
	    
	    String user=userName.getAttribute("value");
	    System.out.println(user);
	    
	    String pass=password.getAttribute("value");
	    System.out.println(pass);
	    
	    
	    WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
	    String forgotten=forgot.getText();
	    System.out.println(forgotten);
	    
	    String type=userName.getAttribute("type");
	    System.out.println(type);
	    
	    String type1=userName.getAttribute("id");
	    System.out.println(type1);
	    
	    String type2=userName.getAttribute("placeholder");
	    System.out.println(type2);
	    
	    String type3=forgot.getAttribute("href");
	    System.out.println(type3);
	}
	

}
