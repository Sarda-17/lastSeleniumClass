package com.lifeshield.pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Reporter;

import com.lifeshield.base.BasePage;
import com.lifeshield.utilities.ExcelLibrary;

public class CustomerPage extends BasePage {
	@FindBy(id = "c-fn")
	private WebElement firstName;

	@FindBy(id = "c-ln")
	private WebElement lastName;

	@FindBy(id = "c-dob")
	private WebElement dob;

	@FindBy(id = "c-gen")
	private WebElement gender;

	@FindBy(id = "c-mob")
	private WebElement mobileNum;

	@FindBy(id = "c-mail")
	private WebElement email;

	@FindBy(id = "c-pan")
	private WebElement pan;

	@FindBy(id = "c-occ")
	private WebElement occupation;

	@FindBy(id = "c-inc")
	private WebElement annualIncome;

	@FindBy(id = "c-addr")
	private WebElement residentialAddress;

	@FindBy(id = "c-note")
	private WebElement alternateContact;

	@FindBy(id = "c-submit-btn")
	private WebElement saveCustomer;

	// List of customer
	@FindBy(xpath = "(//tbody//td)[2]")
	private List<WebElement> customerList;

	// number
	@FindBy(xpath = "(//strong[text()='sarda sahoo'])[1]/../../..//div[@class='tabular-nums']")
	private WebElement customerMobileValidate;

	// pan
	@FindBy(xpath = "(//strong[text()='sarda sahoo'])[1]/../../..//div[@class='font-mono text-[11px] text-slate-500']")
	private WebElement customerPanValidate;

	// PII
	@FindBy(id = "toggle-pii")
	private WebElement toggle;

	// kyc pending
	@FindBy(xpath = "(//tbody//td)[5]/span")
	private WebElement kycStatus;

	// edit button
	@FindBy(xpath = "//button[text()='Edit']")
	private WebElement editButton;

	// cancel edit button
	@FindBy(id = "c-cancel-btn")
	private WebElement cancelEditButton;

	// update customer button
	@FindBy(id = "c-submit-btn")
	private WebElement updateCustomerButton;

	// search bar
	@FindBy(id = "c-search")
	private WebElement searchBar;

	// error message place
	@FindBy(id = "c-err")
	private WebElement errorMessage;

	public CustomerPage(WebDriver driver) {
		super(driver);
	}

	public void addCustomer() throws IOException {

		wait.until(ExpectedConditions.visibilityOf(firstName));
		firstName.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding", 1, 0));

		wait.until(ExpectedConditions.visibilityOf(lastName));
		lastName.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,1));

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,2));

		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, ExcelLibrary.getStringDataFromCell("Customer_Onboarding", 1, 3));

		wait.until(ExpectedConditions.visibilityOf(mobileNum));
		mobileNum.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,4));

		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,5));

		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,6));

		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, ExcelLibrary.getStringDataFromCell("Customer_Onboarding", 1, 7));

		wait.until(ExpectedConditions.visibilityOf(annualIncome));
		annualIncome.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,8));

		wait.until(ExpectedConditions.visibilityOf(residentialAddress));
		residentialAddress.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,9));

		wait.until(ExpectedConditions.visibilityOf(alternateContact));
		alternateContact.sendKeys(ExcelLibrary.getStringDataFromCell("Customer_Onboarding",1,10));

		try {
			wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			saveCustomer.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click()", saveCustomer);

		}

	}

	public void addCustomerValidation() {
		wait.until(ExpectedConditions.visibilityOfAllElements(customerList));
		for (WebElement ele : customerList) {
			if (ele.getText().contains("sarda sahoo")) {
				Reporter.log("customer added", true);
			}

			else {
				Reporter.log("customer not added", true);

			}
		}

	}

	public void kycvalidate() {
		wait.until(ExpectedConditions.visibilityOf(kycStatus));
		if (kycStatus.getText().equals("PENDING")) {
			Reporter.log("kyc is pending", true);
		} else {
			Reporter.log("kyc not pending", true);

		}
	}

	public void mobilePanMaskedValidate() {
		wait.until(ExpectedConditions.visibilityOf(customerMobileValidate));
		if (customerMobileValidate.getText().contains("XXXXXX")) {
			Reporter.log("Customer Mobile Number is Masked", true);

		} else {
			Reporter.log("customer mobile number is not masked", true);

		}

		wait.until(ExpectedConditions.visibilityOf(customerPanValidate));
		if (customerPanValidate.getText().contains("****")) {
			Reporter.log("customer PAN is masked", true);
		} else {
			Reporter.log("customer PAN not masked");
		}
	}

	public void toggleValidate() {
		try {
			wait.until(ExpectedConditions.visibilityOf(toggle));
			toggle.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", toggle);
		}
		if (mobileNum.getText().contains("XXXXXX")) {
			Reporter.log("mobile still masked after clicking PII", true);
		} else {
			Reporter.log("mobile not masked after clicking PII", true);
		}
	}

	public void clickOnEdit() {
		try {
			wait.until(ExpectedConditions.visibilityOf(editButton));
			editButton.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", editButton);
		}
		wait.until(ExpectedConditions.visibilityOf(annualIncome));
		annualIncome.clear();
		annualIncome.sendKeys("250000");

		try {
			wait.until(ExpectedConditions.visibilityOf(cancelEditButton));
			cancelEditButton.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", cancelEditButton);
		}

	}

	public void cancelEditValidate() {

	}

	public void editAgain() {

		try {
			wait.until(ExpectedConditions.visibilityOf(editButton));
			editButton.click();

		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", editButton);
		}
		wait.until(ExpectedConditions.visibilityOf(annualIncome));
		annualIncome.clear();
		annualIncome.sendKeys("2400000");

		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, "Hazardous (+15% Occupation Loading)");

		wait.until(ExpectedConditions.visibilityOf(updateCustomerButton));
		updateCustomerButton.click();

	}

	public void searchPan() {
		wait.until(ExpectedConditions.visibilityOf(searchBar));
		searchBar.sendKeys("SXBPS6632B");

	}

	public void errorMessage() {
		wait.until(ExpectedConditions.visibilityOf(errorMessage));
		if (errorMessage.getText().equals("Duplicate blocked: PAN or Mobile already exists.")) {
			Reporter.log("Error message validated", true);

		} else {
			Reporter.log("Error message not validated", true);

		}
	}

	public void EmptyField() {
		try {
			wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			saveCustomer.click();
		} catch (ElementClickInterceptedException e) {

			js.executeScript("arguments[0].click()", saveCustomer);
		}

	}

	public void validateEmptyField() {
		wait.until(ExpectedConditions.visibilityOf(errorMessage));
		if (errorMessage.getText().equals("Please fill all mandatory (*) fields.")) {
			Reporter.log("All Fields are mandatory Error Msg Validated", true);
		} else {
			Reporter.log("All Fields are mandatory Error Msg Not Validated", true);
		}

	}

	public void wrongMobileNumber() {

		wait.until(ExpectedConditions.visibilityOf(firstName));
		firstName.sendKeys("Rohan");

		wait.until(ExpectedConditions.visibilityOf(lastName));
		lastName.sendKeys("Sharma");

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.sendKeys("17-02-2003");

		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, "Male");

		wait.until(ExpectedConditions.visibilityOf(mobileNum));
		mobileNum.sendKeys("5123456789");

		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys("rohansharma@gmail.com");

		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.sendKeys("SXBPS6632A");

		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, "Standard (Salaried / Professional)");

		wait.until(ExpectedConditions.visibilityOf(annualIncome));
		annualIncome.sendKeys("400000");

		wait.until(ExpectedConditions.visibilityOf(residentialAddress));
		residentialAddress.sendKeys("Bbsr");
		try {
			wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			saveCustomer.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", saveCustomer);
		}
	}

	public void verifyWrongMobile() {
		wait.until(ExpectedConditions.visibilityOf(errorMessage));
		if (errorMessage.getText().equals("Mobile must be 10 digits starting with 6–9.")) {
			Reporter.log("Wrong Mobile Number Entered Msg validated", true);
		} else {
			Reporter.log("Wrong Mobile Number Entered Msg Not validated", true);

		}
	}

	public void correctMobile() {
		wait.until(ExpectedConditions.visibilityOf(mobileNum));
		mobileNum.clear();
		mobileNum.sendKeys("9811223344");

	}

	public void wrongPan() {
		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.clear();
		pan.sendKeys("ABC123456F");
		try {
			wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			saveCustomer.click();
		} catch (ElementClickInterceptedException e) {
			js.executeScript("arguments[0].click()", saveCustomer);
		}

	}

	public void verifyWrongPan() {
		wait.until(ExpectedConditions.visibilityOf(errorMessage));
		if (errorMessage.getText().equals("PAN must be 10 characters (e.g., ABCDE1234F).")) {
			Reporter.log("Wrong Pan Error Msg Validated",true);
		} else {
			Reporter.log("Wrong Pan Error Msg Not Validated",true);

		}
	}
}