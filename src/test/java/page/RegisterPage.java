package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {
	WebDriver driver;

	//-- Personal Details--
	@FindBy(id = "AccountFrm_firstname")
	WebElement firstNameField;

	@FindBy(id = "AccountFrm_lastname")
	WebElement lastNameField;

	@FindBy(id = "AccountFrm_email")
	WebElement emailField;

	@FindBy(id = "AccountFrm_telephone")
	WebElement telephoneField;

	@FindBy(id = "AccountFrm_fax")
	WebElement faxField;

	//-- Address -
	@FindBy(id = "AccountFrm_company")
	WebElement companyField;

	@FindBy(id = "AccountFrm_address_1")
	WebElement address1Field;

	@FindBy(id = "AccountFrm_address_2")
	WebElement address2Field;

	@FindBy(id = "AccountFrm_city")
	WebElement cityField;

	@FindBy(id = "AccountFrm_zone_id")
	WebElement regionDropdown;

	@FindBy(id = "AccountFrm_postcode")
	WebElement zipCodeField;

	@FindBy(id = "AccountFrm_country_id")
	WebElement countryDropdown;

	// -- Login Details--
	@FindBy(id = "AccountFrm_loginname")
	WebElement loginNameField;

	@FindBy(id = "AccountFrm_password")
	WebElement passwordField;

	@FindBy(id = "AccountFrm_confirm")
	WebElement confirmPasswordField;

	// ── Newsletter
	@FindBy(xpath = "//input[@id='AccountFrm_newsletter1']") // Yes radio
	WebElement subscribeYes;

	// -- Privacy Policy & Submit--
	@FindBy(id = "AccountFrm_agree")
	WebElement privacyPolicyCheckbox;

	@FindBy(xpath = "//button[normalize-space()='Continue']")
	WebElement continueButton;

	@FindBy(xpath = "//a[normalize-space()='Logoff']")
	WebElement logoutbutton;

	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement Continuebutton2;

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void enterFirstName(String firstName) {
		firstNameField.sendKeys(firstName);
	}

	public void enterLastName(String lastName) {
		lastNameField.sendKeys(lastName);
	}

	public void enterEmail(String email) {
		emailField.sendKeys(email);
	}

	public void enterTelephone(String phone) {
		telephoneField.sendKeys(phone);
	}

	public void enterfax(String fax) {
		faxField.sendKeys(fax);
	}

	public void entercompany(String company) {
		companyField.sendKeys(company);
	}

	public void enterAddress1(String address) {
		address1Field.sendKeys(address);
	}

	public void enterAddress2(String address2) {
		address2Field.sendKeys(address2);
	}

	public void enterCity(String city) {
		cityField.sendKeys(city);
	}

	public void selectRegion(String region) {
		new Select(regionDropdown).selectByVisibleText(region);
	}

	public void enterZipCode(String zip) {
		zipCodeField.sendKeys(zip);
	}

	public void selectCountry(String country) {
		new Select(countryDropdown).selectByVisibleText(country);
	}

	public void enterLoginName(String loginName) {
		loginNameField.sendKeys(loginName);
	}

	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}

	public void enterConfirmPassword(String password) {
		confirmPasswordField.sendKeys(password);
	}

	public void agreeToPrivacyPolicy() {
		privacyPolicyCheckbox.click();
	}

	public void subscribeNews() {
		subscribeYes.click();
	}

	public void clickContinueButton() {
		continueButton.click();
	}

	public void clickLogOff() {
		logoutbutton.click();
	}

	public void clickContinue2() {
		Continuebutton2.click();
	}

}