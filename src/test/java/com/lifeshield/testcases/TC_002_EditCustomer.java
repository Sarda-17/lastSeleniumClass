package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;

public class TC_002_EditCustomer extends BaseTest {
	@Test(groups = "smoke")
	public void editCustomerDetails() {
		CustomerPage customerPage=new CustomerPage(driver);
		customerPage.clickOnEdit();
		customerPage.editAgain();
		customerPage.searchPan();
		
	}

}
