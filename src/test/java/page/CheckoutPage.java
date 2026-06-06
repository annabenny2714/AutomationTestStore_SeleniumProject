package page;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

	WebDriver driver;

	// Page title
	@FindBy(xpath = "//span[@class='maintext']")
	WebElement pageTitle;

	// Flat shipping rate
	@FindBy(xpath = "//td[contains(text(),'Flat Shipping Rate')]")
	WebElement flatShippingRate;

	// Payment method
	@FindBy(xpath = "//td[contains(text(),'Cash On Delivery')]")
	WebElement paymentMethod;

	// Product name
	@FindBy(xpath = "//a[@class='checkout_heading']")
	WebElement productName;

	// Confirm Order button
	@FindBy(id = "checkout_btn")
	WebElement confirmOrder;

	// Back button
	@FindBy(xpath = "//a[contains(text(),'Back')]")
	WebElement backButton;

	// Success title
	@FindBy(xpath = "//span[@class='maintext']")
	WebElement successTitle;

	// Continue button
	@FindBy(xpath = "//a[contains(text(),'Continue')]")
	WebElement continueButton;

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getPageTitle() {
		return pageTitle.getText();
	}

	public boolean isTitleVisible() {
		return pageTitle.isDisplayed();
	}

	public boolean isProductVisible() {
		return productName.isDisplayed();
	}

	public boolean isShippingRateVisible() {
		return flatShippingRate.isDisplayed();
	}

	public boolean isPaymentMethodVisible() {
		return paymentMethod.isDisplayed();
	}

	public boolean isConfirmOrderVisible() {
		return confirmOrder.isDisplayed();
	}

	public void clickConfirmOrder() throws InterruptedException {
		confirmOrder.click();
		Thread.sleep(2000);
	}

	public boolean isSuccessTitleVisible() {
		return successTitle.isDisplayed();
	}

	public void clickContinue() {
		continueButton.click();
	}

	public void scrollDown() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
	}

}
