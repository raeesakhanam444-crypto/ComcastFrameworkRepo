package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class LoginPage extends WebDriverUtility{ // Rule-1 Create a seperate java class
	                     //Rule-2  Object Creation
	public WebDriver driver; //
	//object(page class) initialization.
	public LoginPage(WebDriver driver) {
		this.driver = driver; //any how i have  a driver object store that browser session 
		//inside that variable so that you can access that driver object inside step 5
		PageFactory.initElements(driver, this); //this refers to current class object
	}
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;

	//Rule 3 : Object Initiation
	//Rule 4 : Object Encapsulation
	
	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
		//Rule 5 : provide Action 
	//********Bussiness method*********
		public void loginToapp(String url, String username , String password) {
			waitForPageToLoad(driver); //we called this from webdriverutility 
			 //this is how we get the driver object inside business method
			driver.get(url);
			driver.manage().window().maximize();
			usernameEdt.sendKeys(username);
			passwordEdt.sendKeys(password);
			loginBtn.click();
			
	
		}
	}
//	
	
	


