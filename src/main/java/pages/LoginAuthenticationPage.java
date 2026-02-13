package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginAuthenticationPage {

    protected WebDriver driver;

    public LoginAuthenticationPage(WebDriver driver) {

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[text()='Verify OTP']")
    public WebElement VerText_otpPage;

    @FindBy(xpath = "//input[@type='text']")
    public List<WebElement> otpInput;

    @FindBy(xpath = "//span[text()='Verify']")
    public WebElement verifyButton;

    @FindBy(xpath = "//span[text()='Resend']")
    public WebElement resendButton;

    public void landingOfAuthPage(){
        VerText_otpPage.isDisplayed();
    }

    public void enterOTP(String otp) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> otpFields = otpInput;

        // Ensure we have enough fields for the OTP
        if (otpFields.size() < otp.length()) {
            throw new RuntimeException("Not enough OTP fields to enter OTP");
        }

        // Send each OTP digit
        for (int i = 0; i < otp.length(); i++) {
            WebElement field = otpFields.get(i);
            wait.until(ExpectedConditions.visibilityOf(field));
            field.clear(); // optional, just in case
            field.sendKeys(String.valueOf(otp.charAt(i)));
        }
    }

    public void clickVerifyButton() {
        verifyButton.click();
    }


}
