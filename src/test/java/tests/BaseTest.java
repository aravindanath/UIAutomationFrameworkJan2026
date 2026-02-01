package tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.Utils;

public class BaseTest {

   protected WebDriver driver;



   @BeforeClass
    public void setUp() {
         driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(50));
         driver.get(Utils.getValue("url"));

   }

    @BeforeMethod
    public void beforeMethod(final ITestResult result) {

        byte[] bytes = ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
        ChainTestListener.embed(bytes, "image/png");
    }

    @AfterMethod
    public void afterMethod(final ITestResult result) {

        if(result.getStatus() == ITestResult.FAILURE) {
            ChainTestListener.log("Test Failed: " + result.getName());
            byte[] bytes = ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
            ChainTestListener.embed(bytes, "image/png");
        } else if(result.getStatus() == ITestResult.SUCCESS) {
            ChainTestListener.log("Test Passed: " + result.getName());
        } else if(result.getStatus() == ITestResult.SKIP) {
            ChainTestListener.log("Test Skipped: " + result.getName());
        }

    }


   @AfterClass
    public void tearDown() throws InterruptedException {
       Thread.sleep(3000);
         if (driver != null) {
              driver.quit();
         }
    }
}
