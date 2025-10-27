package com.basepackage;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseClass {
	
	public static RemoteWebDriver driver;
	
	public static void openBrowser(String BrowserName) {
		
	if(BrowserName.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	} else if(BrowserName.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	}else if(BrowserName.equalsIgnoreCase("safari")) {
		driver=new SafariDriver();
	}else {
		throw new Error("Invalid type"+ BrowserName);
	}
	}
	 public static void maxWindow() {
		 
	    driver.manage().window().maximize();
	}
	
    public static void launchUrl(String url) {
	    driver.get(url);
    }
		
    public static void clickOnElement(WebElement element ) {
    	element.click();
    }
	public static void sendkeysText(WebElement element , String text) {

		element.sendKeys(text);
	}
	public static void closeBrowser() {
		driver.quit();
	}
	}


