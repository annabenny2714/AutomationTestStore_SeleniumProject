package page;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;

	@FindBy(xpath = "//input[@id='filter_keyword']")
	WebElement searchbox;

	@FindBy(xpath = "//a[contains(text(),'Login or register')]")
	WebElement loginregister;

	@FindBy(xpath = "//*[@id=\"main_menu_top\"]/li[1]")
	WebElement specials;

	@FindBy(xpath = "//*[@id=\"main_menu_top\"]/li[2]/a/span")
	WebElement account;

	@FindBy(xpath = "//*[@id=\"main_menu_top\"]/li[3]/a/span")
	WebElement cart;

	@FindBy(xpath = "//*[@id=\"main_menu_top\"]/li[4]/a/span")
	WebElement checkout;

	@FindBy(xpath = "//a[contains(text(),'HOME')]")
	WebElement home;

	@FindBy(xpath = "//*[@id=\"categorymenu\"]/nav/ul/li[8]/a")
	WebElement books;

	@FindBy(tagName = "a")
	List<WebElement> li;

	@FindBy(xpath = "//a[normalize-space()='Login or register']")
	WebElement Loginregisterclick;

	public HomePage(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

	public boolean SearchBoxVerify() {
		return searchbox.isDisplayed();
	}

	public boolean LoginVerify() {
		return loginregister.isDisplayed();
	}

	public boolean SpecialsVerify() {
		return specials.isDisplayed();
	}

	public boolean AccountVerify() {
		return account.isDisplayed();
	}

	public boolean CartVerify() {
		return cart.isDisplayed();
	}

	public boolean CheckoutVerify() {
		return checkout.isDisplayed();
	}

	public boolean BooksSectionVerify() {
		return books.isDisplayed();
	}

	public int LinkCount() {
		return li.size();
	}

	public String PageTitle() {
		return driver.getTitle();

	}

	public void ClickLoginOrRegister() {
		Loginregisterclick.click();
	}

	
}