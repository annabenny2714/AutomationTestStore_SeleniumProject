package base;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.CartPage;
import page.CheckoutPage;
import page.HomePage;
import page.LoginPage;
import page.RegisterPage;

import java.time.Duration;

public class BaseClass {
	public static WebDriver driver;
    public HomePage hp;
    public LoginPage lp;
    public CartPage cp;
    public CheckoutPage chp;
    public RegisterPage rp;
    public static ExtentSparkReporter reporter;           
    public static ExtentTest test; 
    public static ExtentReports extent;
    
   public int count = 5;
    @BeforeTest
    public void setup() {
    	
    	reporter = new ExtentSparkReporter("./AutomationTestReport/june.html");
        reporter.config().setDocumentTitle("Automation Report");
        reporter.config().setReportName("Functional Test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("hostname", "localhost");
        extent.setSystemInfo("os", "windows11");
        extent.setSystemInfo("testername", "Anna");
        extent.setSystemInfo("Browser Name", "chrome");
        
    	
    	ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
	    driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationteststore.com/");
       
    }
    @BeforeMethod
    public void mthd(Method method)
    {
    	
    	 hp = new HomePage(driver);
    	 lp = new LoginPage(driver);
    	 cp = new CartPage(driver);
    	 chp = new CheckoutPage(driver);
    	 rp = new RegisterPage(driver);
    	 
    }
    @AfterTest
    public void teardown() {
    	 extent.flush();
	        driver.quit();
    }
 
}


    
    

