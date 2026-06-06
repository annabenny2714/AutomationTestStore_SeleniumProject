package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	// Page title
	@FindBy(xpath = "//span[@class='maintext']")
	WebElement pageTitle;

	// Login Name field
	@FindBy(id = "loginFrm_loginname")
	WebElement loginName;

	// Password field
	@FindBy(id = "loginFrm_password")
	WebElement password;

	// Login button
	@FindBy(xpath = "//button[@title='Login']")
	WebElement loginButton;

	// Forgot password link
	@FindBy(xpath = "//a[contains(text(),'Forgot your password?')]")
	WebElement forgotPassword;

	// Forgot login link
	@FindBy(xpath = "//a[contains(text(),'Forgot your login?')]")
	WebElement forgotLogin;

	// New customer - Register Account
	@FindBy(xpath = "//a[normalize-space()='Register Account']")
	WebElement registerAccount;

	// Continue button
	@FindBy(xpath = "//button[@title='Continue']")
	WebElement continueButton;

	// cart click
	@FindBy(xpath = "//*[@id=\"main_menu_top\"]/li[3]/a/span")
	WebElement CartClick;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Get page title
	public String getPageTitle() {
		return pageTitle.getText();
	}

	// Click login button
	public void clickLogin(String name, String pwd) throws InterruptedException {
		loginName.clear();
		loginName.sendKeys(name);
		password.clear();
		password.sendKeys(pwd);
		loginButton.click();
		Thread.sleep(3000);
	}
	
	
	
	// Check login name visible
	public boolean isLoginNameVisible() {
		return loginName.isDisplayed();
	}

	// Check password visible
	public boolean isPasswordVisible() {
		return password.isDisplayed();
	}

	// Check login button visible
	public boolean isLoginButtonVisible() {
		return loginButton.isDisplayed();
	}

	// Check forgot password visible
	public boolean isForgotPasswordVisible() {
		return forgotPassword.isDisplayed();
	}

	// Check forgot login visible
	public boolean isForgotLoginVisible() {
		return forgotLogin.isDisplayed();
	}

	// Check register account visible
	public boolean isRegisterAccountVisible() {
		return registerAccount.isDisplayed();
	}

	// Check continue button visible
	public boolean isContinueButtonVisible() {
		return continueButton.isDisplayed();
	}

	// Click forgot password
	public void clickForgotPassword() {
		forgotPassword.click();
	}

	// Click forgot login
	public void clickForgotLogin() {
		forgotLogin.click();
	}

	public void CartClick() {
		CartClick.click();
	

	
	}

	
	}

	

	
		
	



