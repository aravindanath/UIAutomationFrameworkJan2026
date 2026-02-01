package tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;


@Listeners(ChainTestListener.class)
public class TC001 extends BaseTest{

    @Test(description = "Open Leave page from the application menu")
    public void tc001(){
        LoginPage lp = new LoginPage(driver);
        lp.verifyLoginHeader();
        lp.verifyLogin("Admin", "admin123");
        HomePage hp = new HomePage(driver);
        hp.verifyDashboardTitle();
        hp.navigateToLeavePage();
        hp.verifyLeavePageTitle();
    }
}
