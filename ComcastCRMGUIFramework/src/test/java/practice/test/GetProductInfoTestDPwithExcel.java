package practice.test;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileUtility.ExcelUtility;

public class GetProductInfoTestDPwithExcel {
	public class GetProductInfoTestDP {
		@Test(dataProvider = "getData")
		public void getProductInfoTest(String brandName, String productName) {
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("http://amazon.com");
			
			//search product
			driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
			
			//capture product info
			String x = "//span[text()='"+productName+"']/ancestor::div[@class=\"puisg-col-inner\"]/descendant::span[@class=\"a-color-base\"]";
			String price = driver.findElement(By.xpath(x)).getText();
			System.out.println(price);
		}

		@DataProvider
		public Object[][] getData() throws Throwable, IOException{
			
			ExcelUtility eLib = new ExcelUtility();
			int rowCount = eLib.getRowCount("DataProvider");
			Object[][] objArr = new Object[rowCount][2];
			for(int i=0; i<rowCount; i++) {
				objArr[i][0] = eLib.getDataFromExcel("DataProvider", i+1, 0);
				objArr[i][1] = eLib.getDataFromExcel("DataProvider", i+1, 1);}
			
			return objArr;
		}
}
}
