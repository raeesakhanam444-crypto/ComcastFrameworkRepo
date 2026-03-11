package com.comcast.crm.orgtest;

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

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateOrganizationTest {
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
		String OrgName = elib.getDataFromExcel("Contact", 1, 2)+ jLib.getRandomNumber();
		String industry = elib.getDataFromExcel("Contact", 3, 3);
		String type = elib.getDataFromExcel("Contact", 3, 4);
		String Address = elib.getDataFromExcel("Contact", 1, 4);
		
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
		wLib.waitForPageToLoad(driver);
		 driver.get(URL);
		 driver.manage().window().maximize();
		 driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		 driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		 driver.findElement(By.id("submitButton")).click();
		 driver.findElement(By.linkText("Organizations")).click();
		 //Step 3: click on "create Organization" Button
		 driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		 //step 4: enter all details & create new organization
		 driver.findElement(By.name("accountname")).sendKeys(OrgName);
		 //----------------industry dropdown 1--------------------------
		 WebElement elementr= driver.findElement(By.name("industry"));
		 Select t = new Select(elementr);
		 t.selectByVisibleText(industry);
		 //---------------type dropdown 2--------------------------
		 WebElement element2= driver.findElement(By.name("accounttype"));
		 Select t1 = new Select(element2);
		 t1.selectByVisibleText(type);
         driver.findElement(By.name("ship_street")).sendKeys(Address);
         Thread.sleep(2000);
		 driver.findElement(By.xpath("((//div[@align='center'])[2]/descendant::input[@type='button'])[1]")).click();//save button
		 //verify the industries and type info
		 String actIndustries = driver.findElement(By.id("dtlview_Industry")).getText();
		 if(actIndustries.equals(industry)) {
			 System.out.println(industry + "information is verified==PASS");
		 }else {
			 System.out.println(industry+ "information is not verified==FAIL");
		 }
		 String actType = driver.findElement(By.id("mouseArea_Type")).getText();
		 if(actType.equals(type)) {
			 System.out.println(type + "information is verified==PASS");
		 }else {
			 System.out.println(type + "information is not verified==FAIL");
		 }
         //Step 5: Verify Organization name in header of the message
			/*
			 * String headerInfo =
			 * driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			 * if(headerInfo.contains(orgName)) { //because i have partial text
			 * System.out.println(orgName + "is created==PASS"); } else {
			 * System.out.println(orgName + "is not created==FAIL"); } //verify Header
			 * orgName info Expected Result String actOrgName =
			 * driver.findElement(By.xpath("//span[@id='dtlview_Organization Name']")).
			 * getText(); if(orgName.equals(actOrgName)) { //equals because i have complete
			 * name System.out.println(actOrgName + " is created==PASS"); }else {
			 * System.out.println(actOrgName + " is not created==FAIL"); }
			 */
		 //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 //wait.until(ExpectedConditions.visibilityOf(msg));
		 //System.out.println(msg.getText());
		 
		 //Step 6: logout
		// Actions act = new Actions(driver);
		// act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		 //driver.findElement(By.linkText("Sign Out")).click();
		 
		 
		 
	}

	}


