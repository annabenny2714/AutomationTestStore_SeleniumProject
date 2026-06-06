package test;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
public class RegisterTest extends BaseClass {


 
    @Test(priority = 1)
    public void openRegisterPage() {
        driver.get("https://automationteststore.com/index.php?rt=account/create");
     

        Assert.assertTrue(driver.getCurrentUrl().contains("account/create"));
    }

    @Test(priority = 2)
    public void enterFirstName() {
    	test = extent.createTest("FirstName");
        rp.enterFirstName("Anna");
    }

    @Test(priority = 3)
    public void enterLastName() {
    	test = extent.createTest("LastName");
        rp.enterLastName("Benny");
    }

    @Test(priority = 4)
    public void enterEmail() {
    	test = extent.createTest("Email Id");
        rp.enterEmail("AnnaBenny_"+count+"@gmail.com");
    }

    @Test(priority = 5)
    public void enterTelephone() {
    	test = extent.createTest("Telephone");
        rp.enterTelephone("9900568990");
    }
    @Test(priority = 6)
    public void enterfax() {
    	test = extent.createTest("Fax");
        rp.enterfax("12343");
    }

    @Test(priority = 7)
    public void entercompany() {
    	test = extent.createTest("Company");
        rp.entercompany("Tcs");
    }

    @Test(priority = 8)
    public void enterAddress1() {
    	test = extent.createTest("Address-1");
        rp.enterAddress1("123 Sandbox lane");
    }

    @Test(priority = 9)
    public void enterAddress2() {
    	test = extent.createTest("Address-2");
        rp.enterAddress2("221B Baker Street");
    }

    @Test(priority = 10)
    public void enterCity() {
    	test = extent.createTest("City");
        rp.enterCity("London");
    }

    @Test(priority = 10)
    public void selectCountry() {
    	test = extent.createTest("Country");
        rp.selectCountry("United Kingdom");
    }

    @Test(priority = 11)
    public void selectRegion() {
    	test = extent.createTest("Region");
        rp.selectRegion("Cambridgeshire");
    }

    @Test(priority = 12)
    public void enterZipCode() {
    	test = extent.createTest("Zipcode");
        rp.enterZipCode("5678");
    }

    @Test(priority = 13)
    public void enterLoginName() {
    	test = extent.createTest("Login Name");
        rp.enterLoginName("AnnaBenny_"+count);
    }

    @Test(priority = 14)
    public void enterPassword() {
    	test = extent.createTest("Login Password");
        rp.enterPassword("Anna@123");
    }

    @Test(priority = 15)
    public void confirmPassword() {
    	test = extent.createTest("Login Password Confirm");
        rp.enterConfirmPassword("Anna@123");
    }

    @Test(priority = 16)
    public void subscribeNewsletter() {
    	test = extent.createTest("Subcribe News letter");
        rp.subscribeNews();
    }

    @Test(priority = 17)
    public void agreePolicy() {
    	test = extent.createTest("Agree Policy");
        rp.agreeToPrivacyPolicy();
    }
    
    @Test(priority = 18)
    public void clickContinueButton() {
    	test = extent.createTest("Click Continue Button");
        rp.clickContinueButton();
    }
   
    @Test(priority = 19)
    public void verifyRegistrationSuccess() {
    	test = extent.createTest("Verify Registration Success");
        Assert.assertTrue(
            driver.getPageSource().contains("Your Account Has Been Created")
        );
    }
    @Test(priority = 20)
    public void clickLogOff() {
    	test = extent.createTest("Click Log Off");
        rp.clickLogOff();
    }

    
    @Test(priority = 21)
    public void clickContinue2() {
    	test = extent.createTest("Continue Click");
        rp.clickContinue2();
    }

}