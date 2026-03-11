package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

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

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateContactTest1 {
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
    		//generate the random Number
    		
    		//read test script data from Excel file
    		String lastName = elib.getDataFromExcel("contact",1,2) + jLib.getRandomNumber();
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
    		//navigate to contact module
 			//step 6: navigate to Contacts module
 	    	 driver.findElement(By.linkText("Contacts")).click();
 	    	 //Step 7: click on "create Contact" Button
 	    	 driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
 	    	 //step 8: enter all details & create new organization
 	    	 String contactLastName = elib.getDataFromExcel("Contact", 5, 3);
 	    	 driver.findElement(By.name("lastname")).sendKeys(contactLastName);
 	    	 
    		 driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();//save button
    		 
    		 String con_Name = driver.findElement(By.id("dtlview_Last Name")).getText();
    		 
    		 if(con_Name.equals(contactLastName))
    		 {
    			 System.out.println("Contact created with " +contactLastName+ " successfully === PASS ");
    		 }
    		 else {
    			 System.out.println("Contact is not created with " +contactLastName+ " === FAIL ");
    		 }

    		 
    	}

		}

