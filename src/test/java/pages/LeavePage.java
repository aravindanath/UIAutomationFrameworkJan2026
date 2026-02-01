
package pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Utils;

import java.util.List;

public class LeavePage {

   public WebDriver driver;


    public LeavePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@class='oxd-input oxd-input--focus']")
    WebElement fromDateField;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    WebElement toDateField;

    @FindBy(xpath = "(//div[text()='-- Select --'])[1]")
    WebElement leaveTypeDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-option']")
    List<WebElement> leaveTypeOptions;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement searchButton;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span']")
    WebElement recordsFoundMessage;

    public void applyLeave(String fromDate, String toDate) {
//        Utils.waitForElementToBeVisible(driver, fromDateField);
        fromDateField.click();
        fromDateField.clear();
        toDateField.click();
        toDateField.clear();
        fromDateField.sendKeys(fromDate);
        toDateField.sendKeys(toDate);
        leaveTypeDropdown.click();
        for (WebElement option : leaveTypeOptions) {
                option.click();
                ChainTestListener.log("Selected Leave Type: " + option.getText());
                break;
            }
        }



    public void clickSearchButton() {
        searchButton.click();
        ChainTestListener.log("Clicked on Search Button");
    }


    public void verifyRecordsFoundMessage() {
        ChainTestListener.log("Records Found Message: " + recordsFoundMessage.getText());
    }


}

