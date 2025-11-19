package com.Screenshots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotsExamples {

	public static void main(String[] args) throws IOException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//1.Capture Screenshot as Full Page
		File screenshots=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshots,new File(".\\Screenshots\\facebookHomePage.png"));
	
		
		//2.Capture Screenshot of Section of Page.
		
		WebElement facebookTable=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]"));
		File screenshot=facebookTable.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File(".\\Screenshots\\FacebookTable.png"));
		
		//3.Capture Screenshot of Element on a page.
		WebElement logo=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[1]/div/img"));
		File screenshot1=logo.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot1, new File(".\\Screenshots\\FacebookLogo.png"));
		
	}

}
