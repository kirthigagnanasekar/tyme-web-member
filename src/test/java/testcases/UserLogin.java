package testcases;

import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.LoginAuthenticationPage;
import pages.LoginPage;
import pages.RoleSelectionPage;

public class UserLogin {

    WebDriver driver;
    RoleSelectionPage roleSelectionPage;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    LoginAuthenticationPage loginAuthenticationPage;


    public UserLogin(WebDriver driver) {
        this.driver = driver;
        roleSelectionPage = new RoleSelectionPage(driver);
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        loginAuthenticationPage = new LoginAuthenticationPage(driver);
    }

    public void landingOfRoleSelectionPage(){
        roleSelectionPage.roleSelectionPageTitle();
    }

    public void selectTymeMemberRole() {
        roleSelectionPage.clickTymeMemberTile();
    }

    public void clickLoginButtonFromRoleSelectionPage() {
        roleSelectionPage.clickLoginButton();
    }

    public void landingOfLoginPage() {
        loginPage.LoginPageHeading();
    }

    public void enterEmail(String email) {
        loginPage.enterEmail(email);
    }

    public void enterPassword(String password) {
        loginPage.enterPassword(password);
    }

    public void clickLoginButtonFromLoginPage() {
        loginPage.clickLoginButton();
    }

    public void displayOfAuthPage(){
        loginAuthenticationPage.landingOfAuthPage();
    }

    public void enterOTP(String otp) {
        loginAuthenticationPage.enterOTP(otp);
    }

    public void tapVerifyButtonFromAuthPage() {
        loginAuthenticationPage.clickVerifyButton();
    }

    public void landingOfDashboardPage() {
        dashboardPage.displayTyMeServicesHeading();
    }

}
