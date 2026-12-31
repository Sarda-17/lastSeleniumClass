package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;

public class TC_003_EmptyFields extends BaseTest {
	@Test
	public void EmptyField() {
		CustomerPage customerpage=new CustomerPage(driver);
		customerpage.EmptyField();
		customerpage.validateEmptyField();
	}

}
