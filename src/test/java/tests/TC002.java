package tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LeavePage;
import pages.LoginPage;


@Listeners(ChainTestListener.class)
public class TC002 extends BaseTest{

    @Test(description = "Verify the records displayed for when search button clicked")
    public void TC002(){
        LoginPage lp = new LoginPage(driver);
        lp.verifyLoginHeader();
        lp.verifyLogin("Admin", "admin123");
        HomePage hp = new HomePage(driver);
        hp.verifyDashboardTitle();
        hp.navigateToLeavePage();
        hp.verifyLeavePageTitle();
        LeavePage leavePage = new LeavePage(driver);
        leavePage.applyLeave("2023-06-01", "2023-06-10");
        leavePage.clickSearchButton();
        leavePage.verifyRecordsFoundMessage();
    }
}
