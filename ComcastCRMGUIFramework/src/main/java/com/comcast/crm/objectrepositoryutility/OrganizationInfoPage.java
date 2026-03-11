package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {
	
	WebDriver driver;
    public OrganizationInfoPage(WebDriver driver) {         //object initialization
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
   @FindBy(className = "dvHeaderText")
   private WebElement headerMesg;
   @FindBy(xpath = "//span[@id='dtlview_Industry']/font")
   private WebElement resIndustry;
   
public WebElement getHeaderMesg() {
	return headerMesg;
	

}
  public void checkOrgCreated(String OrgName) {
	  if(headerMesg.getText().contains(OrgName)) {
		  System.out.println(OrgName+ "is verified");
	  }
	  else {
		  System.out.println(OrgName+ "is not verified");
	  }
  }
  
  public void checkOrgCreated(String OrgName,String Industry) {
	  if((headerMesg.getText().contains(OrgName)) && (resIndustry.getText().contains(Industry))) {
		  System.out.println(OrgName+ " with " +Industry+ " is verified");
	  }
	  else {
		  System.out.println(OrgName+ " with " +Industry+ " is not verified");
	  }
  }
}
