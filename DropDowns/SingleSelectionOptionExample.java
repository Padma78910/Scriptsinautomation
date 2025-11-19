package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionOptionExample {
		public static void main(String[] args) {
//			System.setProperty("webdriver.chrome.driver","C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\BrowserDriverFiles\\chromedriver.exe");
			ChromeDriver driver=new ChromeDriver();
		    driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		    driver.manage().window().maximize();										
		    WebElement course= driver.findElement(By.id("course"));
		    Select courseName=new Select(course);
		    List<WebElement>courseNameOptions=courseName.getOptions();
		    System.out.println(courseNameOptions.size());
		}
}


