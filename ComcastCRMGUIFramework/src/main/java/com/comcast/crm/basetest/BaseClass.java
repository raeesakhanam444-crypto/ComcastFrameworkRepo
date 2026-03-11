package com.comcast.crm.basetest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.beust.jcommander.Parameter;
import com.comcast.crm.generic.databaseUtility.DataBaseUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.UtilityClassObject;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	
	public DataBaseUtility dbLib = new DataBaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jLib=new JavaUtility();
	public WebDriverUtility wLib = new WebDriverUtility();

	public static WebDriver driver = null; //we have declare this globally to access in  @beforeMethod
	public static WebDriver sDriver;
	

	@BeforeSuite(alwaysRun = true)
	public void configBS() throws SQLException {
		System.out.println("=====Connect to DB======,======report config=======");
		
		/*
		 * //spark report config ExtentSparkReporter spark = new
		 * ExtentSparkReporter("./AdvanceReport/report.html");
		 * spark.config().setDocumentTitle("CRM Test Suite Results");
		 * spark.config().setReportName("CRM Report");
		 * spark.config().setTheme(Theme.DARK);
		 * 
		 * //add Env Info &create test report = new ExtentReports();
		 * report.attachReporter(spark); report.setSystemInfo("OS", "Windows-10");
		 * report.setSystemInfo("BROWSER", "CHROME-100");
		 */
	}
//	@Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	public void configBC() throws Throwable {
		FileUtility fUtility = new FileUtility(); 
		String BROWSER = fUtility.getDataFromProperties("browser"); 
		System.out.println("==========Launch the browser==========");
	    
		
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
		sDriver = driver;
		UtilityClassObject.setDriver(driver);
	}
	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable {
		System.out.println("==========Login==========");
		String URL = fLib.getDataFromProperties("url");
		String USERNAME = fLib.getDataFromProperties("username");
		String PASSWORD = fLib.getDataFromProperties("password");
		LoginPage lp = new LoginPage(driver); //we imported from object repository
		lp.loginToapp(URL, USERNAME, PASSWORD);
	}
	
	@AfterMethod(alwaysRun = true)
	public void configAM() {
		System.out.println("==========Logout==========");
		Homepage hp = new Homepage(driver);
		hp.logout();
	}
	
	@AfterClass(alwaysRun = true)
	public void configAC() {
		System.out.println("==========close the browser==========");
		driver.quit();
	}
	
	@AfterSuite(alwaysRun = true)
	public void configAS() throws SQLException {
		System.out.println("=====Close DB======,======report Backup=======");
		
		
	}

}
