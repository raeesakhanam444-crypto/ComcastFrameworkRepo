package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver driver;
    public Homepage(WebDriver driver) {         //object initialization
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
    @FindBy(linkText = "Organizations")
    private WebElement orgLink;
    @FindBy(xpath ="//img[@alt='Create Organization...']")
    private WebElement addOrgBtn;
    
    public WebElement getAddOrgBtn() {
		return addOrgBtn;
	}
	@FindBy(linkText = "Contacts")
    private WebElement contactlnk;
    @FindBy(linkText = "Campaigns")
    private WebElement campaignlnk;
    @FindBy(linkText = "More")
    private WebElement MoreLink;
    @FindBy(xpath ="//img[@src='themes/softed/images/user.PNG']")
    private WebElement adminImg;
    @FindBy(linkText = "Sign Out")
    private WebElement signOutlnk;
    
    
	public WebElement getAdminImg() {
		return adminImg;
	}

	public WebElement getCampaignlnk() {
		return campaignlnk;
	}

	public WebElement getMoreLink() {
		return MoreLink;
	}

	public WebElement getOrgLink() {
		return orgLink;
	}
	

	public WebElement getContactlnk() {
		return contactlnk;
	}
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getSignOutlnk() {
		return signOutlnk;
	}

	public void navigateToCampaignPage() {
		Actions act = new Actions(driver);
		act.moveToElement(MoreLink).perform();
	}
	public void logout() {
		Actions act = new Actions(driver);
		act.moveToElement(adminImg).perform();
		signOutlnk.click();
	}
    
}
