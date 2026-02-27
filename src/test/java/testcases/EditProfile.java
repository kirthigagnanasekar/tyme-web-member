package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.DashboardPage;
import pages.MyProfilePage;

public class EditProfile {
    WebDriver driver;
    MyProfilePage profilePage;
    DashboardPage dashboardPage;

    public EditProfile(WebDriver driver) {
        this.driver = driver;
        dashboardPage = new DashboardPage(driver);
        profilePage = new MyProfilePage(driver);
    }

    public void clickOnMyAccounts(){
        if(dashboardPage.displayMyAccount()){
            dashboardPage.clickMyAccount();
            System.out.println("Clicked on My Account");
        }
        else{
            System.out.println("Not clicked on My Account");
        }
    }

    public void LandsOnMyAccount()
    {
        profilePage.landingOfMyAccountsPage();
    }

    public void profileTab(){
        if(profilePage.isProfileTabHighlighted()){
            System.out.println("It's already in profile tab");
        }
        else{
            profilePage.profileTabClick();
        }
    }

    public void enterFirstName(String firstNameInput) {
        profilePage.enterFirstName(firstNameInput);
    }

    public void enterLastName(String lastNameInput) {
        profilePage.enterLastName(lastNameInput);
    }

    public void updateGender() {
        profilePage.chooseGender();
    }

    public void tapOnDOBField(){
        profilePage.dobFieldClick();
    }

    public void selectYear(int year){
        profilePage.yearTriggerClick();
        profilePage.chooseYear(year);
    }

    public void selectMonth(String month){
        profilePage.monthTriggerClick();
        profilePage.chooseMonth(month);
    }

    public void selectDate(int day){
        profilePage.chooseDay(day);
    }

    public void updateState(String state){
        profilePage.chooseState(state);
    }

    public void enterZipCode(String zipCode){
        profilePage.enterZipCode(zipCode);
    }

    public void saveAndUpdate(){
        profilePage.saveAndUpdateButtonClick();
        profilePage.updateFromPopUp();
    }
}

