package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class CartTest extends BaseClass {
	
    @Test(priority = 1)
    public void verifyCartURLTest() {
    	test = extent.createTest("Verify CART URL");
        String url = driver.getCurrentUrl();
        System.out.println("Cart URL: " + url);
        Assert.assertTrue(url.contains("cart"));
    }

    @Test(priority = 2)
    public void clickApparelTest()  throws InterruptedException {
    	test = extent.createTest("Click Apparel");
        cp.clickApparel();
        System.out.println("Apparel clicked");
    }

    @Test(priority = 3)
    public void clickShoesTest() 
                throws InterruptedException {
    	test = extent.createTest("Click Shoes");
        cp.clickShoes();
        String url = driver.getCurrentUrl();
        System.out.println("Shoes URL: " + url);
        Assert.assertTrue(url.contains("path"));
    }

    @Test(priority = 4)
    public void clickFirstShoeTest() 
                throws InterruptedException {
    	test = extent.createTest("Click First Shoe Product");
        cp.clickFirstShoe();
        String url = driver.getCurrentUrl();
        System.out.println("Product URL: " + url);
        Assert.assertTrue(url.contains("product_id="));
    }
  
    @Test(priority = 5)
    public void selectColourBlackTest() {
    	test = extent.createTest("Choose color White");
        cp.selectBlack();
        System.out.println("Black selected");
    }

    @Test(priority = 6)
    public void clickAddToCartTest() 
                throws InterruptedException {
    	test = extent.createTest("Click Add To Cart");
        cp.clickAddToCart();
        String url = driver.getCurrentUrl();
        System.out.println("URL: " + url);
        Assert.assertTrue(url.contains("cart"));
    }
    
    @Test(priority = 7)
    public void verifyCartTitleTest() {
    	test = extent.createTest("Verify CART Title");
        String title = cp.getCartTitle();
        System.out.println("Title: " + title);
        Assert.assertTrue(title.contains("SHOPPING CART"));
    }

    @Test(priority = 8)
    public void verifyItemInCartTest() {
    	test = extent.createTest("Verify Item in Cart");
        Assert.assertTrue(cp.isCartQuantityVisible());
        System.out.println("Item in cart");
    }
    
    @Test(priority = 9)
    public void clickCheckoutTest() 
                throws InterruptedException {
    	test = extent.createTest("Click Checkout");
        cp.clickCheckout();
        Thread.sleep(2000);
        String url = driver.getCurrentUrl();
        System.out.println("Checkout URL: " + url);
        Assert.assertTrue(url.contains("checkout"));
    }
}

	
	
