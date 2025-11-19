package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingAnApplicationExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\BrowserDriverFiles\\chromedriver.exe " );
		ChromeDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    driver.manage().window().maximize();
	    String Expected_URL="https://www.facebook.com/";
	    System.out.println(Expected_URL);
	    String ActualURL=driver.getCurrentUrl();
	    System.out.println(ActualURL);
	    if(Expected_URL.equals(ActualURL)) {
	    	System.out.println("pass");
	    }
	    else {
	    	System.out.println("fail");
	    }
	    if(Expected_URL.equalsIgnoreCase(ActualURL)) {
	    	System.out.println("pass");
	    }
	    else {
	    	System.out.println("fail");
	    }
	    if(Expected_URL.contains(ActualURL)) {
	    	System.out.println("true");
	    }
	    else {
	    	System.out.println("false");
	    }
	}
	
}
