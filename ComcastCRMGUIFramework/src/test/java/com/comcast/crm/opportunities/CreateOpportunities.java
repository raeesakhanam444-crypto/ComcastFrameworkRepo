package com.comcast.crm.opportunities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateOpportunities {
public static void main(String[] args) throws Throwable {
	// create Object
				FileUtility flib = new FileUtility();
				ExcelUtility elib = new ExcelUtility();
				JavaUtility jLib = new JavaUtility();
				WebDriverUtility wLib = new WebDriverUtility();
				// read commondata from fileUtility
				String BROWSER = flib.getDataFromProperties("browser");
				String URL = flib.getDataFromProperties("url");
				String USERNAME = flib.getDataFromProperties("username");
				String PASSWORD = flib.getDataFromProperties("password");
				// generate the random Number and test script data
				String OpportunName = elib.getDataFromExcel("Oppurtunities", 3, 1) + jLib.getRandomNumber();
				String Related = elib.getDataFromExcel("Oppurtunities", 10, 3);

				WebDriver driver = null;
				if (BROWSER.equals("chrome")) {
					driver = new ChromeDriver();
				} else if (BROWSER.equals("firefox")) {
					driver = new FirefoxDriver();
				} else if (BROWSER.equals("edge")) {
					driver = new EdgeDriver();
				} else {
					driver = new ChromeDriver();
				}

				// Step 1: login to app
				wLib.waitForPageToLoad(driver);
				driver.get(URL);
				driver.manage().window().maximize();
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
				driver.findElement(By.id("submitButton")).click();
				//navigate to the opportunities module
				driver.findElement(By.linkText("Opportunities")).click();
				driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();
				driver.findElement(By.name("potentialname")).sendKeys(OpportunName);
			    driver.findElement(By.xpath("(//img[@title='Select'])[1]")).click();
			    //switching the child window
			    wLib.switchToTabOnURL(driver, "Accounts&action");
			    driver.findElement(By.id("search_txt")).sendKeys(Related);
			    driver.findElement(By.name("search")).click();
			    driver.findElement(By.xpath("//a[text()='"+Related+"']")).click();
			    //switching to parent window
			    wLib.switchToTabOnURL(driver, "Potentials&action");
			    driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[2]")).click();
			    
				
}
}
