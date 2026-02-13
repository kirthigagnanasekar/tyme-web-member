package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    protected WebDriver driver;

    public DashboardPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[text()='TyMe Services']")
    public WebElement TyMe_ServicesHeading;

    public void displayTyMeServicesHeading(){
        TyMe_ServicesHeading.isDisplayed();
    }

    //SideNavigation Bar elements
    @FindBy(xpath = "//span[normalize-space() = 'My Account']")
    private WebElement myAccount;

    public boolean displayMyAccount(){
        return myAccount.isDisplayed();
    }
    public void clickMyAccount(){
        myAccount.click();
    }
}
