package com.comcast.crm.orgtestusingpom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateOrganizationTestUsingPOM {
public static void main(String[] args) throws Throwable {
		
		//create Object
    	FileUtility flib = new FileUtility();
    	ExcelUtility elib = new ExcelUtility();
    	JavaUtility jLib=new JavaUtility();
    	WebDriverUtility wLib= new WebDriverUtility();
    	
    	//read commondata from fileUtility
		String BROWSER =flib.getDataFromProperties("browser");
		String URL =flib.getDataFromProperties("url");
		String USERNAME =flib.getDataFromProperties("username");
		String PASSWORD =flib.getDataFromProperties("password");
		//generate the random Number and test script data
		String OrgName = elib.getDataFromExcel("ORG", 1, 1)+ jLib.getRandomNumber();
		String industry = elib.getDataFromExcel("ORG", 3, 3);
		String type = elib.getDataFromExcel("ORG", 1, 4);
		String Address = elib.getDataFromExcel("ORG", 1, 5);
		
		WebDriver driver = null;
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
			}
		else if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
			}
		else {
			driver = new ChromeDriver();
		}
		
		//Step 1: login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		//LoginPage lp = PageFactory.initElements(driver, LoginPage.class); we are simplifying this 
  //object(page class) initialization. go to login class create the constructor inside we can do the initialization
//and while creating you to pass driver object inside it.
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(URL,USERNAME,PASSWORD);
		//lp.getUsernameEdt().sendKeys("admin");
		//lp.getPasswordEdt().sendKeys("admin");
		//lp.getLoginBtn().click();
//***********According to the rule of automation we should not hardcode the 
		//xpaths also we should that from POM class************
		//***********According to the rule of automation we should not allow to modify the xpath in the test scripts if UI changes

		//go to pom class and change**********
		
		//step 2: navigate to Organization module
		Homepage op = new Homepage(driver);
		op.getOrgLink().click();
		//step 3: click on "create Organization" button
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNewOrgBtn().click();
		
		
		//step 4: enter all the datails & create new organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createOrg(OrgName,Address);
		
		//verify Header mesg Expected Result
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actOrgName  = oip.getHeaderMesg().getText();
		if(actOrgName.contains(OrgName)) {
			System.out.println(OrgName + " name is verified ==Pass");
		}else {
			System.out.println(OrgName + " name is not verified ==fail");
		}
		
		//step 5 logout
		op.logout();
		
		
		
	}

	}




