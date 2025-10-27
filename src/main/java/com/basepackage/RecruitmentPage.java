package com.basepackage;
import static com.basepackage.BaseClass.*;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecruitmentPage {
	
	public RecruitmentPage () {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//span[text()=\"Recruitment\"]")
	public WebElement recruitment;
	
	@FindBy(css="button[class='oxd-button oxd-button--medium oxd-button--secondary']")
	public WebElement addbutton; 
	
	@FindBy(css="input[placeholder='First Name']")
	public WebElement firstname;
	
	@FindBy(css="input[placeholder='Middle Name']")
	public WebElement middlename;
	
	@FindBy(css="input[placeholder='Last Name']")
	public WebElement lastname;
	
	@FindBy(css=".oxd-select-text.oxd-select-text--active")
	public WebElement vacancy;
	
	@FindBy(css=".oxd-select-text-input")
	public WebElement vacancypost;
	
	@FindBy(xpath="(//input[@placeholder='Type here'])[1]")
	public WebElement Email;
	
	@FindBy(xpath="(//input[@placeholder='Type here'])[2]")
	public WebElement contact;
	
	@FindBy(css="input[placeholder='Enter comma seperated words...']")
	public WebElement keywords;
	
	@FindBy(css="input[placeholder='yyyy-dd-mm']")
	public WebElement calender;
	
	@FindBy(css="textarea[placeholder='Type here']")
	public WebElement notes;
	
	@FindBy(css=".oxd-icon.bi-check.oxd-checkbox-input-icon")
	public WebElement consent;
	
	@FindBy(css="button[type='submit']")
	public WebElement saveData;
	
	public void searchRecruitment() {
	  clickOnElement(recruitment);
	}	
	public void addButton() {
		clickOnElement(addbutton);
		
	}
	public void firstName() {
	    sendkeysText(firstname, "Anika");  
	   
	}
	public void middleName() {
		sendkeysText(middlename, "Anil");
	}
	
	public void lastName() {
	    sendkeysText(lastname, "Joshi");
	}
	public void vacancyBox() {
		clickOnElement(vacancy);
		
	}
	public void vacancyPost() {
		clickOnElement(vacancypost);
	}
	public void enterEmail() {
		sendkeysText(Email, "anikajoshi123@gmail.com");
	}
	public void enterContact() {
		sendkeysText(contact, "9988998899");
	}
	public void enterKeywords() {
		sendkeysText(keywords, "Java,selenium");
	}
	public void enterCalender() {
		clickOnElement(calender);
	}
	public void enterNotes() {
		sendkeysText(notes, "abcd");
	}
	public void consentData() {
		clickOnElement(consent);
	}
	public void saveCandidateData() {
		clickOnElement(saveData);
	}
	}
	
	
	

    