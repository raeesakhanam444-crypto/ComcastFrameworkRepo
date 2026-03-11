package com.comcast.crm.baseclassorg;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.UtilityClassObject;
import com.comcast.crm.listenerUtility.LIstenerImplemtClass;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;

public class CreateOrgNameWithAsserts extends BaseClass {
	
	@Test(groups ="smokeTest")
	//Create Organization with Organization Name and Address
	public void createOrgTest() throws EncryptedDocumentException, IOException
	{
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
		Homepage hp = new Homepage(driver);
		ExcelUtility excutility = new ExcelUtility();
		hp.getOrgLink().click();
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create org page");

		hp.getAddOrgBtn().click();
		UtilityClassObject.getTest().log(Status.INFO, "Create a new Org");
		
		CreatingNewOrganizationPage crneworgpage = new CreatingNewOrganizationPage(driver);
		
		String address = excutility.getDataFromExcel("ORG", 1, 5);
		JavaUtility jUtility = new JavaUtility();
		int randomNumber = jUtility.getRandomNumber();
		String orgName = excutility.getDataFromExcel("ORG", 1, 1) + randomNumber;
		crneworgpage.createOrg(orgName,address);
		UtilityClassObject.getTest().log(Status.INFO, orgName+ "========>Create a new org<========");

		
		
		//verify
		OrganizationInfoPage oinfop = new OrganizationInfoPage(driver);
		oinfop.checkOrgCreated(orgName);		
	}
	
	@Test //Create Organization with Organization Name , Industry, and Address
	public void createOrgWithIndustry() throws EncryptedDocumentException, IOException
	{
		Homepage hp = new Homepage(driver);
		ExcelUtility excutility = new ExcelUtility();
		hp.getOrgLink().click();
		hp.getAddOrgBtn().click();
		
		CreatingNewOrganizationPage crneworgpage = new CreatingNewOrganizationPage(driver);
		JavaUtility jUtility = new JavaUtility();
		int randomNumber = jUtility.getRandomNumber();
		String orgName = excutility.getDataFromExcel("ORG", 1, 1) + randomNumber;
		String address = excutility.getDataFromExcel("org", 1, 5);
		String industry = excutility.getDataFromExcel("org", 1, 3);
		crneworgpage.createOrg(orgName, address,industry);
		
		//Verify
		OrganizationInfoPage oinfop = new OrganizationInfoPage(driver);
		oinfop.checkOrgCreated(orgName,industry);
		
	}
	
	@Test
	public void createOrgWithIndustryandPhoneNumber() throws EncryptedDocumentException, IOException
	{
		Homepage hp = new Homepage(driver);
		ExcelUtility excutility = new ExcelUtility();
		
		hp.getOrgLink().click();
		hp.getAddOrgBtn().click();
		
		CreatingNewOrganizationPage crneworgpage = new CreatingNewOrganizationPage(driver);
		JavaUtility jUtility = new JavaUtility();
		int randomNumber = jUtility.getRandomNumber();
		String orgName = excutility.getDataFromExcel("ORG", 1, 1) + randomNumber;
		String address = excutility.getDataFromExcel("ORG", 1, 5);
		String phoneNumber =excutility.getDataFromExcel("ORG", 1, 2);
		String industry = excutility.getDataFromExcel("ORG", 1, 3);
		
		crneworgpage.createOrg(orgName, industry, phoneNumber, address);
		
//		//Verify
		OrganizationInfoPage oinfop = new OrganizationInfoPage(driver);
		oinfop.checkOrgCreated(orgName,industry);
	}

}
