package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    protected WebDriver driver;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Tyme Member Login']")
    public WebElement VerText_LoginPage;

    @FindBy(xpath = "//input[@name='email']")
    public WebElement Email_Input;

    @FindBy(name = "password")
    public WebElement Password_Input;

    @FindBy(xpath = "//span[text()='Login']")
    public WebElement LoginButton;

    @FindBy(xpath = "//span[text()='Forgot Password?']")
    public WebElement Forgot_Password_Link;

    @FindBy(xpath = "//a[text()='Create Account']")
    public WebElement Create_Account_Link;

    public void LoginPageHeading(){
        VerText_LoginPage.isDisplayed();
    }

    public void enterEmail(String email){
        Email_Input.sendKeys(email);
    }

    public void enterPassword(String password){
        Password_Input.sendKeys(password);
    }

    public void clickLoginButton(){
        LoginButton.click();
    }
}
