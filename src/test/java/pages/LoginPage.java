package pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Utils;

public class LoginPage {

   public WebDriver driver;


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@class='oxd-input oxd-input--active' and @name='username']")
    WebElement usernameField;

    @FindBy(xpath = "//input[@class='oxd-input oxd-input--active' and @name='password']")
    WebElement passwordField;

    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")
    WebElement loginButton;

    @FindBy(xpath = "//p[text()='Forgot your password? ']")
    WebElement forgotPasswordLink;

    @FindBy(xpath = "//h5[text()='Login']")
    WebElement loginHeader;


    public void verifyLoginHeader() {
        Utils.assertTitle(loginHeader, "Login");
        ChainTestListener.log("Title: Login is verified"+ loginHeader.getText());
    }


    public void verifyLogin(String username, String password) {
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();

    }


}

