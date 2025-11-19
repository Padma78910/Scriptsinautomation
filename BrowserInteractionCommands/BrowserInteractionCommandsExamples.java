package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandsExamples {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\EclipseWorkspace\\Core\\BrowserDriverFiles");
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(5000);
		//get(); command
		driver.get("https://www.facebook.com/");
		//maximize();
		Thread.sleep(5000);
		driver.manage().window();
		//getPageSource();
		Thread.sleep(3000);
		//driver.getPageSource();
		String code=driver.getPageSource();
		System.out.println(code);
		//getTitlle();
		//driver.getTitle();
		String title=driver.getTitle();
		System.out.println("the title of the facebook application is:"+ title);

		//getCurrentUrl();
		//driver.getCurrentUrl();
		String url=driver.getCurrentUrl();
		System.out.println(title);

		//navigate().to();
		driver.navigate().to("https://www.amazon.in");

		//navigate().back();
		Thread.sleep(3000);
		driver.navigate().back();
		//navigate().forward();
		Thread.sleep(3000);
		driver.navigate().forward();
		//navigate().refresh();
		Thread.sleep(3000);
		driver.navigate().refresh();
		//close();
		//driver.close();
		//quit();
		driver.quit();
	}

}
