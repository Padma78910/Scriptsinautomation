	package com.RadioButtons;
	
	import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
	
	public class RadioButtonsExamples {
	
		public static void main(String[] args) {
			System.setProperty("webdriver.chrome.driver","C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\BrowserDriverFiles\\chromedriver.exe");
			ChromeDriver driver=new ChromeDriver();
		    driver.get("https://echoecho.com/htmlforms10.htm");
		    driver.manage().window().maximize();
	    WebElement tableProperty=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td/input[2]"));
	    List<WebElement>group1Elements=tableProperty.findElements(By.name("group1"));
//	   int group1=group1Elements.size();
//	   System.out.println(group1);
	   
	    System.out.println(group1Elements.size());
			
	    
	    for(int i=0;i<group1Elements.size();i++) {
	    	
	    	group1Elements.get(i).click();
	    }
		}
	
	}
