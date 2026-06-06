package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class HomeTest extends BaseClass {

	@Test(priority = 1)
	public void pagetitletest() {
		test = extent.createTest("Verify HomePage URL");
		String title = hp.PageTitle();

		Assert.assertTrue(title.contains("automation"));
	}

	@Test(priority = 2)
	public void searchboxtest() {
		test = extent.createTest("Search Box Verify");
		Assert.assertTrue(hp.SearchBoxVerify());
	}

	@Test(priority = 3)
	public void loginregistertest() {
		test = extent.createTest("Verify LoginRegister Button");
		Assert.assertTrue(hp.LoginVerify());
	}

	@Test(priority = 4)
	public void specialstest() {
		test = extent.createTest("Specials Verify");
		Assert.assertTrue(hp.SpecialsVerify());
	}

	@Test(priority = 5)
	public void accounttest() {
		test = extent.createTest("Verify Account");
		Assert.assertTrue(hp.AccountVerify());
	}

	@Test(priority = 6)
	public void carttest() {
		test = extent.createTest("Verify Cart");
		Assert.assertTrue(hp.CartVerify());
	}

	@Test(priority = 7)
	public void checkouttest() {
		test = extent.createTest("Verify Checkout");
		Assert.assertTrue(hp.CheckoutVerify());
	}
	
	@Test(priority = 10)
	public void bookstest() {
		test = extent.createTest("Verify Book");
		Assert.assertTrue(hp.BooksSectionVerify());
	}

	@Test(priority = 11)
	public void linkcounttest() {
		test = extent.createTest("Link Count Test");
		System.out.println("Total no of links = " + hp.LinkCount());
	}

	@Test(priority = 12)
	public void clickLoginRegisterTest() {
		test = extent.createTest("Click LoginRegister Button");
		hp.ClickLoginOrRegister();
		String url = driver.getCurrentUrl();
		System.out.println("URL: " + url);
		Assert.assertTrue(url.contains("login"));
	}
}