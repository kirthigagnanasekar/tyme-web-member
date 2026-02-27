package stepDefinitions;

import base.DriverManager;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Hook;
import org.openqa.selenium.WebDriver;
import testcases.EditProfile;
import testcases.UserLogin;

public class LoginAsTyMe_Member {

    WebDriver driver;
    UserLogin userLogin;
    EditProfile editProfile;

    @Given("I launch the application URL")
    public void i_launch_the_application_url() {
        driver = DriverManager.getDriver();
        driver.get("https://development.tymeinstitute.com/");
        userLogin = new UserLogin(driver);
        editProfile = new EditProfile(driver);
    }

    @Then("I should land on the role selection page")
    public void i_should_land_on_the_role_selection_page() {

        userLogin.landingOfRoleSelectionPage();
    }

    @Then("I choose the TyMe member tile")
    public void i_choose_the_tyme_member_tile() {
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
    public void i_enter_a_valid_password(String password) {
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
    }

    @When("I tap on My accounts from side navigation bar")
    public void iTapOnMyAccountsFromSideNavigationBar() {
        editProfile.clickOnMyAccounts();
    }


    @Then("I lands on My accounts page")
    public void iLandsOnMyAccountsPage() {
        editProfile.LandsOnMyAccount();
    }

    @Then("I verify I am on My profile page")
    public void iVerifyIAmOnMyProfilePage() {
        editProfile.profileTab();
    }

    @Then("I change the First Name as {string}")
    public void iChangeTheFirstNameAs(String firstName) {
        editProfile.enterFirstName(firstName);
    }

    @And("I change the Last Name as {string}")
    public void iChangeTheLastNameAs(String lastName) {
        editProfile.enterLastName(lastName);
    }

    @Then("I updated the gender")
    public void iUpdatedTheGender() {
       editProfile.updateGender();
    }

    @Then("I update my Date of Birth and select year {string} {string} {string} drop down")
    public void iUpdateMyDateOfBirth(int year) {
        editProfile.tapOnDOBField();
        editProfile.selectYear(year);
    }

    @Then("I update my Date of Birth as {int} {string} {int}")
    public void iUpdateMyDateOfBirthAsMarch(int day, String month, int year) {
        editProfile.tapOnDOBField();
        editProfile.selectYear(year);
        editProfile.selectMonth(month);
        editProfile.selectDate(day);
    }

    @Then("I updated a state as {string}")
    public void iUpdatedAStateAs(String state) {
        editProfile.updateState(state);
    }

    @Then("I updated a zipcode as {string}")
    public void iUpdatedAZipcodeAs(String zipCode) {
        editProfile.enterZipCode(zipCode);
    }

    @And("I updated my profile")
    public void iUpdatedMyProfile() {
        editProfile.saveAndUpdate();
    }

}

