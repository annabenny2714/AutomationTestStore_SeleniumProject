package test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseClass;
import utility.ExcelUtil;

public class LoginTest extends BaseClass {
	
	
 @DataProvider(name="loginData")
	 
	 public Object[][] getData() throws Exception{
	 
	 
		 
		 String path ="C:\\Users\\betsy\\Desktop\\Automationteststore.xlsx";
				 
				 return ExcelUtil.getTestData(path,"Sheet1");
		 
	 }
	 
	 @Test(priority =10,dataProvider = "loginData")
	 public void validLoginTest(String username,String password) throws InterruptedException
	 {
		 test = extent.createTest("Data Driven Test"+username);
		 lp.clickLogin(username, password);
		 System.out.println("Executed for:"+username);
		 
	 }

    @Test(priority = 1)
    public void verifyLoginURLTest() {
    	test = extent.createTest("Verify Login URL Test");
        String url = driver.getCurrentUrl();
        System.out.println("URL: " + url);
        Assert.assertTrue(url.contains("login"));
    }
    
    @Test(priority = 2)
    public void verifyPageTitleTest() {
    	test = extent.createTest("Verify Page Title Test");
        String title = lp.getPageTitle();
        System.out.println("Title: " + title);
        Assert.assertTrue(title.contains("ACCOUNT LOGIN"));
    }

 
    @Test(priority = 3)
    public void verifyLoginNameVisibleTest() {
    	test = extent.createTest("Login Name Visibility Test");
        Assert.assertTrue(lp.isLoginNameVisible());
        System.out.println("Login name visible");
    }

  
    @Test(priority = 4)
    public void verifyPasswordVisibleTest() {
    	test = extent.createTest("Password Visibility Test");
        Assert.assertTrue(lp.isPasswordVisible());
        System.out.println("Password visible");
    }

    @Test(priority = 5)
    public void verifyLoginButtonVisibleTest() {
    	test = extent.createTest("Login Button Visiblity Test ");
        Assert.assertTrue(lp.isLoginButtonVisible());
        System.out.println("Login button visible");
    }

    @Test(priority = 6)
    public void verifyForgotPasswordVisibleTest() {
    	test = extent.createTest("Verify Forget Password Visibility Test");
        Assert.assertTrue(lp.isForgotPasswordVisible());
        System.out.println("Forgot password visible");
    }

    @Test(priority = 7)
    public void verifyForgotLoginVisibleTest() {
    	test = extent.createTest("Verify Forget Login Visibility Test ");
        Assert.assertTrue(lp.isForgotLoginVisible());
        System.out.println("Forgot login visible");
    }
    
    @Test(priority = 8)
    public void verifyRegisterAccountVisibleTest() {
    	test = extent.createTest("Verify Register Account Visibility Test ");
        Assert.assertTrue(lp.isRegisterAccountVisible());
        System.out.println("Register account visible");
    }

    @Test(priority = 9)
    public void verifyContinueButtonVisibleTest() {
    	test = extent.createTest("Verify Continue Button Visibility Test ");
        Assert.assertTrue(lp.isContinueButtonVisible());
        System.out.println("Continue button visible");
    }
      @Test(priority = 11)
        public void clickcart() {
    	  test = extent.createTest("Click Cart Test ");
            lp.CartClick();
            String url = driver.getCurrentUrl();
            System.out.println("URL: " + url);
            Assert.assertTrue(url.contains("cart"));
        } 
        
    }

