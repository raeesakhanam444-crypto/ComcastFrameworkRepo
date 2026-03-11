package practice.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
//@Listeners(com.comcast.crm.listenerUtility.LIstenerImplemtClass.class) 
//for example writing this @Listeners annotation for 1000 classes is tedious job we may forget to write
//then even though that particular class is getting failed screenshot will not be captured.
//so, we are enabling this feature in suite level...
public class InvoiceTestListeners extends BaseClass{
	@Test
	public void createInvoiceTest() {
		//taking screenshot for the failed test script
		System.out.println("execute createInvoiceTest");
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, "Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");
		
	}
	
	@Test
	public void createInvoicewithContactTest() {
		System.out.println("execute createInvoiceContactTest");
		
	}

}
