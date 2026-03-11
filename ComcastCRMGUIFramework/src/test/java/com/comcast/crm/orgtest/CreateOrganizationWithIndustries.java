package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateOrganizationWithIndustries {
	public static void main(String[] args) throws Throwable {
		//create Object
    	FileUtility flib = new FileUtility();
    	ExcelUtility elib = new ExcelUtility();
    	JavaUtility jLib=new JavaUtility();
    	WebDriverUtility wLib = new WebDriverUtility();
    	
    	//read commondata from fileUtility
		String BROWSER =flib.getDataFromProperties("browser");
		String URL =flib.getDataFromProperties("url");
		String USERNAME =flib.getDataFromProperties("username");
		String PASSWORD =flib.getDataFromProperties("password");
		//generate the random Number and test script data
		String OrgName = elib.getDataFromExcel("ORG", 1, 1)+ jLib.getRandomNumber();
		String Industry = elib.getDataFromExcel("ORG", 1, 3);
		String Address = elib.getDataFromExcel("ORG", 1, 4);
		
//    	
//			Sheet sh= wb.getSheet("org");
//		Row row = sh.getRow(4);
//		String orgName = row.getCell(2).getStringCellValue() +randomInt;
//		String orgName1 = row.getCell(2).getStringCellValue();
//		String orgName2 = row.getCell(2).getStringCellValue();
//		String orgName3 = row.getCell(2).getStringCellValue();
//		wb.close();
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
		 driver.manage().window().maximize();
		 driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		 driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		 driver.findElement(By.id("submitButton")).click();
		 driver.findElement(By.linkText("Organizations")).click();
		 //Step 3: click on "create Organization" Button
		 driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		 //step 4: enter all details & create new organization
		 driver.findElement(By.name("accountname")).sendKeys(OrgName);
		 WebElement indSelect = driver.findElement(By.name("industry"));
		 wLib.select(indSelect, Industry);
         driver.findElement(By.name("ship_street")).sendKeys(Address);
         Thread.sleep(2000);
		 driver.findElement(By.xpath("(//input[@title=\"Save [Alt+S]\"])[1]")).click();//save button
//         Step 5: Verify Organization name in header of the message
		 String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		 if(headerInfo.contains(OrgName)) { //because i have partial text
			System.out.println(OrgName + "is created==PASS"); 
		 }
		 else {
			 System.out.println(OrgName + "is not created==FAIL");
		 }
//		 //verify Header orgName info Expected Result
//		 String actOrgName = driver.findElement(By.xpath("//span[@id='dtlview_Organization Name']")).getText();
//		 if(OrgName.equals(actOrgName)) { //equals because i have complete name
//			 System.out.println(actOrgName + " is created==PASS");
//		 }else {
//			 System.out.println(actOrgName + " is not created==FAIL");
//		 }
//		 //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//		 //wait.until(ExpectedConditions.visibilityOf(msg));
//		 //System.out.println(msg.getText());
//		 
//		 //Step 6: logout
//		// Actions act = new Actions(driver);
//		// act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
//		 //driver.findElement(By.linkText("Sign Out")).click();
//		 
//		 
		 
	}

	}


