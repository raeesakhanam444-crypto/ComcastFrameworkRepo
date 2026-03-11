package practice.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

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
	public Object[][] getData(){
		Object[][] objArr = new Object[3][2];
		objArr[0][0] = "realme phone";
		objArr[0][1] = "14x 5G Smartphone 6+128GB, Carbon Black, 6.67-inch Screen, 120Hz Display, 5000mAh Battery, 50MP AI Camera, MediaTek Dimensity 6300, ArmorShell Protection, IP64";
		

		objArr[1][0] = "realme phone";
		objArr[1][1] = "GT 7T 5G Smartphone 12+256GB, IceSense Blue, 6.8 inch Screen, 120Hz Display, 120W Ultra Charge, 7000mAh Battery, 58MP AI Camera, MediaTek Dimensity 8400 Chipset, IP68";
		
		
	    objArr[2][0] = "realme phone";
		objArr[2][1] = "14T 5G Smartphone 8+256GB, Black,";
		
		return objArr;
	}
}
