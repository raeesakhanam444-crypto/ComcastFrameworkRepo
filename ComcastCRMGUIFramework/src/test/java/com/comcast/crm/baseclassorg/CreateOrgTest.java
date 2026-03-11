package com.comcast.crm.baseclassorg;

import java.io.FileInputStream;
import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;

	public class CreateOrgTest extends BaseClass {
		
		@Test(groups ="smokeTest")
		//Create Organization with Organization Name and Address
		public void createOrgTest() throws EncryptedDocumentException, IOException
		{
			Homepage hp = new Homepage(driver);
			ExcelUtility excutility = new ExcelUtility();
			hp.getOrgLink().click();
			hp.getAddOrgBtn().click();
			
			CreatingNewOrganizationPage crneworgpage = new CreatingNewOrganizationPage(driver);
			
			String address = excutility.getDataFromExcel("ORG", 1, 5);
			JavaUtility jUtility = new JavaUtility();
			int randomNumber = jUtility.getRandomNumber();
			String orgName = excutility.getDataFromExcel("ORG", 1, 1) + randomNumber;
			crneworgpage.createOrg(orgName,address);
			
			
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
			
//			//Verify
			OrganizationInfoPage oinfop = new OrganizationInfoPage(driver);
			oinfop.checkOrgCreated(orgName,industry);
		}
	}
