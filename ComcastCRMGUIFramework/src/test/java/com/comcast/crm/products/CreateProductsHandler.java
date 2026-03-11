package com.comcast.crm.products;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateProductsHandler {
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
				String ProName = elib.getDataFromExcel("Products", 2, 3) + jLib.getRandomNumber();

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
				//navigate to the products module
				driver.findElement(By.linkText("Products")).click();
				driver.findElement(By.xpath("//img[@alt='Create Product...']")).click();
				driver.findElement(By.xpath("//input[@name='productname']")).sendKeys(ProName);
				//date 
				String startDate = jLib.getSystemDateYYYYDDMM();
				driver.findElement(By.name("sales_start_date")).sendKeys(startDate);
				String endDate = jLib.getRequiredDateYYYYDDMM(15);
				driver.findElement(By.name("sales_end_date")).sendKeys(endDate);
				String startDate1 = jLib.getSystemDateYYYYDDMM();
				driver.findElement(By.id("jscal_field_start_date")).sendKeys(startDate1);
				String endDate1 = jLib.getRequiredDateYYYYDDMM(15);
				driver.findElement(By.id("jscal_field_expiry_date")).sendKeys(endDate1);
				WebElement s = driver.findElement(By.name("assigned_user_id"));
				s.click();
				wLib.select(s, "Bill Gates");
				driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
				System.out.println("----------DONE----------");

}}
