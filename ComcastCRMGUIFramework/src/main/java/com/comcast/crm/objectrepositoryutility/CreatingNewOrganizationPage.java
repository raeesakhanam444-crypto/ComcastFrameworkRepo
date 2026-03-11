package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationPage {

	WebDriver driver;
    public CreatingNewOrganizationPage(WebDriver driver) {         //object initialization
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
	@FindBy(name = "accountname")
	private WebElement orgNameEdt;
	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveBtn;
	@FindBy(name= "industry")
	private WebElement industryDD;
	@FindBy(name="ship_street")
	private WebElement addressEd;
	@FindBy(id="phone")
	private WebElement phonenum;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getIndustryDD() {
		return industryDD;
	}
	public WebElement getPhonenum() {
		return phonenum;
	}
	public WebElement getOrgNameEdt() {
		return orgNameEdt;
	}
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	public WebElement getAddressEd() {
		return addressEd;
	}
	
	public void createOrg(String orgName) {
		orgNameEdt.sendKeys(orgName);
		saveBtn.click();
	}
	public void createOrg(String orgName,String Address) {
		orgNameEdt.sendKeys(orgName);
		addressEd.sendKeys(Address);
		saveBtn.click();
	}
	
	public void createOrg(String orgName,String Address, String pindustry) {
		orgNameEdt.sendKeys(orgName);
		Select sel = new Select(industryDD);
		sel.selectByVisibleText(pindustry);
		addressEd.sendKeys(Address);
		saveBtn.click();
	}
	
	public void createOrg(String orgName, String pindustry, String phone,String Address) {
		orgNameEdt.sendKeys(orgName);
		Select sel = new Select(industryDD);
		sel.selectByVisibleText(pindustry);
		phonenum.sendKeys(phone);
		addressEd.sendKeys(Address);
		saveBtn.click();
	}
	
	
	
}
