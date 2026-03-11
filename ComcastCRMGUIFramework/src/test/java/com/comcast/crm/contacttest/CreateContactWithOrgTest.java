package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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

public class CreateContactWithOrgTest {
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
		String Conorg = elib.getDataFromExcel("Contact", 7, 2)+ jLib.getRandomNumber();
		
		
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
		 //Step 2: navigate to Organization module
		 driver.findElement(By.linkText("Organizations")).click();
		 //Step 3: click on "create Organization" Button
		 driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		 //step 4: enter all details & create new organization
		 driver.findElement(By.name("accountname")).sendKeys(Conorg);
		 WebElement element= driver.findElement(By.xpath("//select[@name='assigned_user_id']"));
		 Select t = new Select(element);
		 t.selectByVisibleText("A");
         driver.findElement(By.name("ship_street")).sendKeys("Bengaluru");
         Thread.sleep(2000);
		 driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();//save button
		//Step 5: Verify Organization name in header of the message
			
			String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			 if(headerInfo.contains(Conorg)) { //because i have partial text
			 System.out.println(Conorg + "is created==PASS"); } else {
			 System.out.println(Conorg + "is not created==FAIL"); } //verify Header
			 
		 //navigate to contact module
			//step 6: navigate to Contacts module
	    	 driver.findElement(By.linkText("Contacts")).click();
	    	 //Step 7: click on "create Contact" Button
	    	 driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	    	 //step 8: enter all details & create new organization
	    	 driver.findElement(By.name("lastname")).sendKeys(Conorg);
	    	 //Before clicking on save button click on lookup window and dynamically to pass integration test case
	    	 driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
	    	 //switch to child window
	    	 wLib.switchToTabOnURL(driver, "module=Accounts");
				/*
				 * Set<String> set = driver.getWindowHandles(); Iterator<String> it =
				 * set.iterator(); while(it.hasNext()){ String windowID = it.next();
				 * driver.switchTo().window(windowID);
				 * 
				 * String actUrl = driver.getCurrentUrl();
				 * if(actUrl.contains("module=Accounts")) break;
				 * 
				 * }
				 */
	    	 driver.findElement(By.name("search_text")).sendKeys(Conorg);
	    	 driver.findElement(By.name("search")).click();
	    	 driver.findElement(By.xpath("//a[text()='"+Conorg+"']")).click(); //xpath is also dynamically created in runtime- Dynamic xpath
	    	 //switch to parent window
	    	 wLib.switchToTabOnURL(driver, "Contacts&action");
				/*
				 * Set<String> set1 = driver.getWindowHandles(); Iterator<String> it1 =
				 * set1.iterator(); while(it1.hasNext()){ String windowID = it1.next();
				 * driver.switchTo().window(windowID);
				 * 
				 * String actUrl = driver.getCurrentUrl();
				 * if(actUrl.contains("Contacts&action")) { break;
				 * 
				 * }
				 * 
				 * }
				 */
	    	 driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
	    	 
		    	//verify Header phone number info Expected Result
		    	 headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		    	 if(headerInfo.contains(Conorg)) { //equals because i have complete name
		    		 System.out.println(Conorg + "header verified==PASS");
		    	 }else {
		    		 System.out.println(Conorg + "header is verified==FAIL");
		    	 }
		    	//verify Header orgName info Expected Result
		    	 String actorgName = driver.findElement(By.xpath("//td[@id='mouseArea_Organization Name']")).getText();
		    	 if(actorgName.trim().equals(Conorg)) { //equals because i have complete name //trim ignore spaces 
		    		 System.out.println(Conorg + "information is created==PASS");
		    	 }else {
		    		 System.out.println(Conorg + "information is created==FAIL");
		    	 }
		    	 
//		    	 Thread.sleep(2000);
//		    	 driver.quit();
		 
		 
		 

	}
}


	


