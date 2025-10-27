package com.basepackage;

import static com.basepackage.BaseClass.*;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BaseTestClass {
	
	public BaseTestClass () {
		PageFactory.initElements(driver, this);
	}
	
  @FindBy(css="input[placeholder='Username']")
  public WebElement username;
  
  @FindBy(css="input[placeholder='Password']")
  public WebElement password;
  
  @FindBy(css="button[type='submit']")
  public WebElement loginbutton;
  
  public void setUserName() {
	  sendkeysText(username, "Admin");
  }
  public void setPassword() {
	  sendkeysText(password, "admin123");
  }
  
  public void clickLogin() {
	  clickOnElement(loginbutton);
  }

}
