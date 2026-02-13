package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RoleSelectionPage {

    protected WebDriver driver;

    public RoleSelectionPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Choose Your Login']")
    public WebElement VerText_RoleSelection;

    @FindBy(xpath = "//span[text()='TyMe Member']")
    public WebElement tymeMemberTile;

    @FindBy(xpath = "//span[text()='Nurse']")
    public WebElement nurseTile;

    @FindBy(xpath = "//span[text()='Practitioner']")
    public WebElement practitionerTile;

    @FindBy(xpath = "//span[text()='Greeter']")
    public WebElement greeterTile;

    @FindBy(xpath = "//span[text()='Login']")
    public WebElement loginButton;

    public void roleSelectionPageTitle(){
        VerText_RoleSelection.isDisplayed();
    }

    public void clickTymeMemberTile() {
        tymeMemberTile.click();
    }

    public void clickLoginButton(){
        loginButton.click();
    }


}
