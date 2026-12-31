package com.lifeshield.base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.lifeshield.base.*;
import com.lifeshield.pages.LoginPage;

public class BaseTest extends BasePage {

	@Parameters("browser")
	
	@BeforeClass
	public void setup(String browser) {
		if (browser.equals("chrome")) {
			driver=new ChromeDriver();

			
		} else if (browser.equals("edge")) {
			driver=new EdgeDriver();
		}{

		}
		driver.get("file:///C:/Users/sarda/OneDrive/Desktop/LifeInsurance_India.html");
		LoginPage loginPage=new LoginPage(driver);
		loginPage.clickOnInsurance();
		loginPage.login();
	
	}
	@AfterClass
	public void teardown() {
		driver.quit();
	}
	
	
}
