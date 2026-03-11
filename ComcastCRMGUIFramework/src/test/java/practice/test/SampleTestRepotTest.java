package practice.test;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;

public class SampleTestRepotTest extends BaseClass{
	ExtentReports report;
	@Test
	public void createContactTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://49.249.28.218:8888/");
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		
		ExtentTest test = report.createTest("createContactTest");
		   
		test.log(Status.INFO, "login to app");
		test.log(Status.INFO, "navigate to contact page");
		test.log(Status.INFO, "Create Contact");
		
		
		Assert.assertEquals("HDFC", "HDFgC");	
		System.out.println("login to app");

}
	
	@Test
	public void createContactWithOrgTest() {
		
		
		   ExtentTest test = report.createTest("createContactTest");
		   
		test.log(Status.INFO, "login to app");
		test.log(Status.INFO, "navigate to contact page");
		test.log(Status.INFO, "Create Contact");
		
		if("HDFC".equals("HDFC")) {
			test.log(Status.INFO, "Contact is created");

		}else {
			test.log(Status.INFO, "Contact is not created");
	}
		
		System.out.println("login to app");

}
	
	@Test
	public void createContactWithPhoneNumber() {
		
		
		   ExtentTest test = report.createTest("createContactTest");
		   
		test.log(Status.INFO, "login to app");
		test.log(Status.INFO, "navigate to contact page");
		test.log(Status.INFO, "Create Contact");
		if("HDFC".equals("HDFCdjfh")) {
			test.log(Status.PASS, "Contact is created");

		}else {
			test.log(Status.FAIL, "Contact is not created");
			Assert.assertEquals("gdsg", "geg");
	}
		
		System.out.println("login to app");

}
	}
