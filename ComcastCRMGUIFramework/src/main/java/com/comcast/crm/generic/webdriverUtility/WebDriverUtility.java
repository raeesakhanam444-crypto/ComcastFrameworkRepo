package com.comcast.crm.generic.webdriverUtility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	// creation of implicitly wait generic method
	public void waitForPageToLoad(WebDriver driver) { //During the development of the test script they have to 
//send browser session so that this library will get to know that i need to wait for this browser
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); 
	}
	
	// creation of explicitly wait generic method
	public void waitForElementPresent(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	//switchTo window based on url
	public void switchToTabOnURL(WebDriver driver, String partialURL) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();
		while(it.hasNext()){
			String windowID = it.next();
			driver.switchTo().window(windowID);
			
			String actUrl = driver.getCurrentUrl();
			if(actUrl.contains(partialURL)){
				break;
			}
		}
		}
		
		//switchTo window based on title
		public void switchToTabOnTITLE(WebDriver driver, String partialTITLE) {
			Set<String> set = driver.getWindowHandles();
			Iterator<String> it = set.iterator();
			while(it.hasNext()){
				String windowID = it.next();
				driver.switchTo().window(windowID);
				
				String actUrl = driver.getCurrentUrl();
				if(actUrl.contains(partialTITLE)){
					break;
				}
			}
			}
			
			//switchTo frame
			public void SwitchToFrame(WebDriver driver, int index) {
				driver.switchTo().frame(index);
			}
			public void SwitchToFrame(WebDriver driver, String nameID) {
				driver.switchTo().frame(nameID);
			}
			public void SwitchToFrame(WebDriver driver, WebElement element) {
				driver.switchTo().frame(element);
			}
			
			//switchTo frame
			public void switchToAlertAndAccept(WebDriver driver) {
				driver.switchTo().alert().accept();
			}
			public void switchToAlertAndCancel(WebDriver driver) {
				driver.switchTo().alert().dismiss();
			}
			
			//select class
			public void select(WebElement element, String text) {
				Select sel = new Select(element);
				sel.selectByVisibleText(text);
			}
			public void select(WebElement element, int index) {
				Select sel = new Select(element);
				sel.selectByIndex(index);
			}
			
			//Actions class
			public void mousemoveOnElement(WebDriver driver, WebElement element) {
				Actions act = new Actions(driver);
				act.moveToElement(element).perform();
			}
			public void doubleClick(WebDriver driver, WebElement element) {
				Actions act = new Actions(driver);
				act.doubleClick(element).perform();
			}
		
		
		
	}

