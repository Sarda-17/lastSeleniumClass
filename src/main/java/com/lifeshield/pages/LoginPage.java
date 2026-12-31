package com.lifeshield.pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.lifeshield.base.BasePage;

public class LoginPage extends BasePage {
	public WebDriver driver;
	
	@FindBy(xpath="//button[text()='Insurance Advisor (IRDAI IC-38)']")
	private WebElement insuranceAdvisor;
	
	@FindBy(xpath="//button[text()='KYC & AML Compliance Analyst']")
	private WebElement kyc;
	
	
	@FindBy(xpath="//button[text()='Medical Underwriter']")
	private WebElement medicalUnderwriter;
	
	
	@FindBy(xpath="//button[text()='Policy Servicing & Billing']")
	private WebElement policyServicing;
	
	
	@FindBy(xpath="//button[text()='Claims Examiner (Maker)']")
	private WebElement claimExaminer;
	
	
	@FindBy(xpath="//button[text()='Compliance Checker & Grievance']")
	private WebElement complianceCheck;
	
	
	@FindBy(xpath="//button[text()='System Administrator']")
	private WebElement systemAdmin;
	
	
	@FindBy(xpath="//button[text()='Customer (Policyholder)']")
	private WebElement customer;
	
	
	@FindBy(id="login-email")
	private WebElement username;
	
	
	@FindBy(id="login-pass")
	private WebElement password;
	
	@FindBy(id="remember-cred")
	private WebElement checkbox;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement signin;
	
	public LoginPage(WebDriver driver) {
		super(driver);
	
	}
	
	public void clickOnInsurance() {
		try {
			wait.until(ExpectedConditions.visibilityOf(insuranceAdvisor));
			insuranceAdvisor.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", insuranceAdvisor);
		
		}
	}
	
	
	public void clickOnkyc() {
		try {
			wait.until(ExpectedConditions.visibilityOf(kyc));
			kyc.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", kyc);
		
		}
	}
	
	
	public void clickOnmedicalUnderwriter() {
		try {
			wait.until(ExpectedConditions.visibilityOf(medicalUnderwriter));
			medicalUnderwriter.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", medicalUnderwriter);
		
		}
	}
	
	public void clickOnpolicyServicing() {
		try {
			wait.until(ExpectedConditions.visibilityOf(policyServicing));
			policyServicing.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", policyServicing);
		
		}
	}
	
	
	public void clickOnclaimExaminer() {
		try {
			wait.until(ExpectedConditions.visibilityOf(claimExaminer));
			claimExaminer.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", claimExaminer);
		
		}
	}
	
	public void clickOncomplianceCheck() {
		try {
			wait.until(ExpectedConditions.visibilityOf(complianceCheck));
			complianceCheck.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", complianceCheck);
		
		}
	}
	
	public void clickOnsystemAdmin() {
		try {
			wait.until(ExpectedConditions.visibilityOf(systemAdmin));
			systemAdmin.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", systemAdmin);
		
		}
	}
	
	public void clickOncustomer() {
		try {
			wait.until(ExpectedConditions.visibilityOf(customer));
			customer.click();
		} catch (Exception e) {

		js.executeScript("arguments[0].click()", customer);
		
		}
	}
	
	public void login() {
		
		wait.until(ExpectedConditions.visibilityOf(username));
		username.clear();
		username.sendKeys(properties.getProperty("username(InsuranceAdvisor)"));
		
		wait.until(ExpectedConditions.visibilityOf(password));
		password.clear();
		password.sendKeys(properties.getProperty("password(InsuranceAdvisor)"));
		
		try {
			wait.until(ExpectedConditions.visibilityOf(checkbox));
			checkbox.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", checkbox);
			
		}
		
		try {
			wait.until(ExpectedConditions.visibilityOf(signin));
			signin.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", signin);
			
		}
		
		
		
		
		
	}
	












}
