package test;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
public class CheckoutTest extends BaseClass {

    @Test(priority = 1)
    public void verifyCheckoutURLTest() {
    	test = extent.createTest("Verify Checkout URL");
        String url = driver.getCurrentUrl();
        System.out.println("Checkout URL: " + url);
        Assert.assertTrue(url.contains("confirm"));
    }

    @Test(priority = 2)
    public void verifyCheckoutTitleTest() {
    	test = extent.createTest("Verify Checkout Title");
        String title = chp.getPageTitle();
        System.out.println("Title: " + title);
        Assert.assertTrue(
            title.contains("CHECKOUT CONFIRMATION"));
    }
    
    @Test(priority = 3)
    public void verifyProductVisibleTest() {
    	test = extent.createTest("Verify Product Visbility");
        Assert.assertTrue(chp.isProductVisible());
        System.out.println("Product visible");
    }
    
    @Test(priority = 4)
    public void verifyShippingRateTest() {
    	test = extent.createTest("Verify Shipping Rate");
        Assert.assertTrue(chp.isShippingRateVisible());
        System.out.println("Shipping rate visible");
    }

    
    @Test(priority = 5)
    public void verifyPaymentMethodTest() {
    	test = extent.createTest("Verify Payment Method");
        Assert.assertTrue(chp.isPaymentMethodVisible());
        System.out.println("Payment method visible");
    }

 
    @Test(priority = 6)
    public void verifyConfirmOrderVisibleTest() {
    	test = extent.createTest("Verify Confirm Order Visibility");
        Assert.assertTrue(chp.isConfirmOrderVisible());
        System.out.println("Confirm Order visible");
    }

    
    @Test(priority = 7)
    public void clickConfirmOrderTest() throws InterruptedException {
    	test = extent.createTest("Verify Click Confirm");
        chp.clickConfirmOrder();
        String url = driver.getCurrentUrl();
        System.out.println("After confirm URL: " + url);
        Assert.assertTrue(url.contains("checkout"));
    }
} 


