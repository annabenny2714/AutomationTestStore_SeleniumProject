package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	WebDriver driver;

	// Apparel & Accessories menu
	@FindBy(xpath = "//*[@id=\"categorymenu\"]/nav/ul/li[2]/a")
	WebElement apparelMenu;

	// Shoes submenu
	@FindBy(xpath = "//a[normalize-space()='Shoes']")
	WebElement shoesMenu;

	// First shoe product
	@FindBy(xpath = "//a[@title='Womens high heel point toe stiletto sandals ankle strap court shoes']")
	WebElement firstHeels;

	@FindBy(xpath = "(//a[@title='Add to Cart'])[1]")
	WebElement firstheeladdtocart;

	// Colour black radio button

	@FindBy(id = "option347763")
	WebElement colourBlack;

	// Quantity
	@FindBy(id = "product_quantity")
	WebElement quantity;

	// Add to Cart button
	@FindBy(xpath = "//a[normalize-space()='Add to Cart']")
	WebElement addToCart;

	// Cart title
	@FindBy(xpath = "//span[@class='maintext']")
	WebElement cartTitle;

	// Product in cart
	@FindBy(xpath = "//th[normalize-space()='Quantity']")
	WebElement cartQuantity;

	// Checkout button
	@FindBy(id = "cart_checkout2")
	WebElement checkoutButton;

	// Constructor
	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Click Apparel & Accessories
	public void clickApparel() throws InterruptedException {
		apparelMenu.click();
		Thread.sleep(1000);
	}

	// Click Shoes
	public void clickShoes() throws InterruptedException {
		shoesMenu.click();
		Thread.sleep(1000);
	}

	// Click first shoe
	public void clickFirstShoe() throws InterruptedException {
		firstHeels.click();
		Thread.sleep(1000);

	}

	// Select black colour
	public void selectBlack() {
		colourBlack.click();
	}

	// Click Add to Cart
	public void clickAddToCart() throws InterruptedException {
		addToCart.click();
		Thread.sleep(2000);
	}

	// Get cart title
	public String getCartTitle() {
		return cartTitle.getText();
	}

	// Check cart title visible
	public boolean isCartTitleVisible() {
		return cartTitle.isDisplayed();
	}

	// Check quantity visible
	public boolean isCartQuantityVisible() {
		return cartQuantity.isDisplayed();
	}

	// Click checkout
	public void clickCheckout() {
		checkoutButton.click();
	}
}