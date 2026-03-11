package practice.test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryTestListener {
	
	@Test(retryAnalyzer = com.comcast.crm.listenerUtility.RetryListenerImp.class)
	public void activateSim() {
		//this test case is getting failed and it will execute for 5 times 
		//retry analyzer will execute only for failed test scripts if test is 
		//getting pass it will not execute
		
		System.out.println("execute createInvoiceTest");
		Assert.assertEquals("", "Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");
		
	}

}
