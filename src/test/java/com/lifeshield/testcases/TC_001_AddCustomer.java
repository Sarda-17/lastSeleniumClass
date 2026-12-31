package com.lifeshield.testcases;

import java.io.IOException;

import org.testng.annotations.Test;
import com.lifeshield.base.*;
import com.lifeshield.pages.CustomerPage;


public class TC_001_AddCustomer extends BaseTest{

	@Test
	public void registerCustomer() throws IOException {
		CustomerPage customerPage=new CustomerPage(driver);
		customerPage.addCustomer();
		customerPage.addCustomerValidation();
		
	}
	
//	@Test(dependsOnMethods = "registerCustomer()",retryAnalyzer = RetryAnalyzer.class)
//	public void kycValidate() {
//		CustomerPage customerPage=new CustomerPage(driver);
//
//		customerPage.kycvalidate();
//		customerPage.mobilePanMaskedValidate();
//		customerPage.toggleValidate();
//		
//	}

}