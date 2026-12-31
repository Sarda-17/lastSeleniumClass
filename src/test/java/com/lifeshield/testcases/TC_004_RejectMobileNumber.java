package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;

public class TC_004_RejectMobileNumber extends BaseTest {
@Test(priority = 1)

public void WrongMobileNumber() {
	CustomerPage customerpage=new CustomerPage(driver);
	customerpage.wrongMobileNumber();
	customerpage.verifyWrongMobile();
	
	}
@Test(priority = 2)
public void wrongPan() {
	CustomerPage customerpage=new CustomerPage(driver);
	customerpage.correctMobile();
	customerpage.wrongPan();
	customerpage.verifyWrongPan();
}

}
