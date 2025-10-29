package com.testpackage;

import org.testng.annotations.Test;
import com.basepackage.RecruitmentPage;


public class RecruitmentTestPage {
	
	@Test
	public static void recruitmentPage() throws InterruptedException {
	  TestPages test=new TestPages();
	  test.loginPage();
	  RecruitmentPage rcr=new RecruitmentPage();
	  rcr.searchRecruitment();
	  Thread.sleep(2000);
	  rcr.addButton();
	  Thread.sleep(2000);
	  rcr.firstName();
	  Thread.sleep(2000);
	  rcr.middleName();
	  Thread.sleep(2000);
	  rcr.lastName();
	  Thread.sleep(2000);
	  rcr.vacancyBox();
	  Thread.sleep(2000);
	  rcr.vacancyPost();
	  Thread.sleep(2000);
	  rcr.enterEmail();
	  Thread.sleep(2000);
	  rcr.enterContact();
	  Thread.sleep(2000);
	  rcr.enterKeywords();
	  Thread.sleep(2000);
	  rcr.enterCalender();
	  Thread.sleep(2000);
	  rcr.enterNotes();
	  Thread.sleep(2000);
	  rcr.consentData();
	  Thread.sleep(2000);
	  rcr.saveCandidateData();
	  
	}

}
