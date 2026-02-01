package pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Utils;

public class HomePage {

   public WebDriver driver;


    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement dashboardtitle;

    @FindBy(xpath = "//span[text()='Leave']")
    WebElement leaveMenu;

    @FindBy(xpath = "//h6[text()='Leave']")
    WebElement leavePageTitle;



    public void verifyDashboardTitle() {
        Utils.assertTitle(dashboardtitle, "Dashboard");
        ChainTestListener.log("Title: "+ dashboardtitle.getText());
    }

    public void navigateToLeavePage() {
        ChainTestListener.log("Leave Menu is displayed? "+leaveMenu.isDisplayed());
        leaveMenu.click();
    }

    public void verifyLeavePageTitle() {
        Utils.assertTitle(leavePageTitle, "Leave");
        ChainTestListener.log("Title:"+ leavePageTitle.getText());
    }
}

