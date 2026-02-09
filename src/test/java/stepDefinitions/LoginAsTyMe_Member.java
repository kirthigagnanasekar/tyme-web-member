package stepDefinitions;

import base.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Hook;
import org.openqa.selenium.WebDriver;
import testcases.UserLogin;

public class LoginAsTyMe_Member {

    WebDriver driver;
    UserLogin userLogin;

    @Given("I launch the application URL")
    public void i_launch_the_application_url() {
        driver = DriverManager.getDriver();
        driver.get("https://development.tymeinstitute.com/");
        userLogin = new UserLogin(driver);
    }

    @Then("I should land on the role selection page")
    public void i_should_land_on_the_role_selection_page() {

        userLogin.landingOfRoleSelectionPage();
    }

    @Then("I choose the TyMe member tile")
    public void i_choose_the_tyme_member_tile()
    {
        userLogin.selectTymeMemberRole();
    }

    @And("I tap on the Login button")
    public void i_tap_on_the_Login_button() {

        userLogin.clickLoginButtonFromRoleSelectionPage();
    }

    @Then("the Login page should be displayed")
    public void the_Login_page_should_be_displayed() {
        userLogin.landingOfLoginPage();
    }

    @When("I enter a valid email address as {string}")
    public void i_enter_a_valid_email_address(String email) {

        userLogin.enterEmail(email);
    }

    @And("I enter a valid password as {string}")
    public void i_enter_a_valid_password(String password)
    {
        userLogin.enterPassword(password);
    }

    @And("I tap on the Login button from login page")
    public void i_tap_on_the_Login_button_from_login_page() {
        userLogin.clickLoginButtonFromLoginPage();
    }

    @Then("I should land on the Authentication page")
    public void i_should_land_on_the_Authentication_page() {
        userLogin.displayOfAuthPage();
    }

    @When("I enter the 6 digit OTP {string}")
    public void i_enter_the_6_digit_OTP(String otp) {

        userLogin.enterOTP(otp);
    }

    @And("I tap on the Verify button")
    public void i_tap_on_the_Verify_button() {
        userLogin.tapVerifyButtonFromAuthPage();
    }

    @Then("I should land on the dashboard")
    public void i_should_land_on_the_dashboard() {
        userLogin.landingOfDashboardPage();
        DriverManager.quitDriver();
    }
    }

