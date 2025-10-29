package com.testpackage;

import static com.basepackage.BaseClass.*;
import org.testng.annotations.Test;
import com.basepackage.BaseTestClass;
import com.basepackage.RecruitmentPage;

public class TestPages {  
	
  @Test
  public  void loginPage() throws InterruptedException {
	  
	  openBrowser("Chrome");
	  Thread.sleep(2000);
	  launchUrl("https://opensource-demo.orangehrmlive.com");
	  Thread.sleep(2000);
	  maxWindow();
	  Thread.sleep(2000);
	  BaseTestClass usr= new BaseTestClass();
	  usr.setUserName();
	  Thread.sleep(2000);
	  usr.setPassword();
	  Thread.sleep(2000);
	  usr.clickLogin();
	  Thread.sleep(2000);
  }

}
