package pages;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyProfilePage {

    protected WebDriver driver;
    private WebDriverWait wait;
    JavascriptExecutor js;

    public MyProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.js = (JavascriptExecutor) driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(id = "radix-«r8»-trigger-profile")
    private WebElement profileTabHeading;

    @FindBy(id = "radix-«r8»-trigger-family")
    private WebElement familyTabHeading;

    @FindBy(xpath = "//span[normalize-space()='My Profile']/ancestor::button")
    private WebElement profileTab;

    @FindBy(xpath = "//label[text()='First Name']/parent::*//input[@type='text']")
    private WebElement firstName;

    @FindBy(xpath = "//label[text()='Last Name']/parent::*//input[@type='text']")
    private WebElement lastName;

    @FindBy(xpath = "//label[contains(text(),'Gender')]/parent::*//button[@type='button']")
    private WebElement genderButton;

    @FindBy(xpath = "//div[@role='presentation']//span[text()='Male']")
    private WebElement maleButton;

    @FindBy(xpath = "//div[@role='presentation']//span[text()='Female']")
    private WebElement femaleButton;

    @FindBy(xpath = "//label[text()='Date Of Birth']/following-sibling::button//span")
    private WebElement dobField;

    @FindBy(xpath = "//div[@class='flex justify-center items-center gap-2 mt-2']//button[@role='combobox'][1]")
    private WebElement yearTrigger;

    @FindBy(xpath = "//div[@class='flex justify-center items-center gap-2 mt-2']//button[@role='combobox'][2]")
    private WebElement monthTrigger;

    @FindBy(xpath = "//label[normalize-space()='State']/following-sibling::button")
    private WebElement stateDropDown;

    @FindBy(xpath = "//button[@data-slot='button']//span[normalize-space()='Save & Update']")
    private WebElement saveAndUpdateButton;

    @FindBy(xpath = "//div[@role='dialog']//span[text()='Update']")
    private WebElement updateButtonFromPopUp;

    @FindBy(xpath = "(//input[@type='number'])[2]")
    private WebElement zipCodeField;

    public void landingOfMyAccountsPage()
    {
       if(profileTabHeading.isDisplayed() && familyTabHeading.isDisplayed()){
           System.out.println("Landed in My Accounts Page");
       }
       else{
           System.out.println("Not Landed in My Accounts Page");
       }
    }

    public boolean isProfileTabHighlighted() {
        return profileTab.getAttribute("aria-selected").equals("true");
    }

    public void profileTabClick(){
        wait.until(ExpectedConditions.visibilityOf(profileTab));
        profileTab.click();
    }

    public void enterFirstName(String firstNameInput) {

        // Ensure the element is visible and interactable
        wait.until(ExpectedConditions.visibilityOf(firstName));

        // Attempt to clear using Ctrl+A and Delete
        firstName.sendKeys(Keys.CONTROL + "a"); // Select all text
        firstName.sendKeys(Keys.DELETE);      // Delete selected text

        // Enter the new input
        firstName.sendKeys(firstNameInput);
    }

    public void enterLastName(String lastNameInput) {
        // Ensure the element is visible and interactable
        wait.until(ExpectedConditions.visibilityOf(lastName));

        // Attempt to clear using Ctrl+A and Delete
        lastName.sendKeys(Keys.CONTROL + "a"); // Select all text
        lastName.sendKeys(Keys.DELETE);      // Delete selected text

        // Enter the new input
        lastName.sendKeys(lastNameInput);
    }

    public void chooseGender() {
        String exGender = genderButton.getText();
        wait.until(ExpectedConditions.visibilityOf(genderButton)).click();
        if(exGender.equals("Male")){
            wait.until(ExpectedConditions.visibilityOf(femaleButton)).click();
            System.out.println("Gender is updated as Female");
        }
        else{
            wait.until(ExpectedConditions.visibilityOf(maleButton)).click();
            System.out.println("Gender is updated as Male");
        }

    }
    public void dobFieldClick(){
        wait.until(ExpectedConditions.visibilityOf(dobField));
        dobField.click();
    }

    public void yearTriggerClick(){
        yearTrigger.click();
    }

    public void chooseYear(int year) {
        String existingYearText = yearTrigger.getText();
        int existingYear = Integer.parseInt(existingYearText);

        if (existingYear == year) {
            int changeYear = (year == 1998) ? 1999 : 1990;
            WebElement selectYear = driver.findElement(
                    By.xpath("//span[normalize-space()='" + changeYear + "']"));
            wait.until(ExpectedConditions.visibilityOf(selectYear)).click();
            System.out.println("Changed the month as " + changeYear + " as an exiting year is same as input");
        }
        else {
            WebElement selectYear = driver.findElement(
                    By.xpath("//span[normalize-space()='" + year + "']"));
            js.executeScript("arguments[0].scrollIntoView(true);", selectYear);
            wait.until(ExpectedConditions.visibilityOf(selectYear)).click();
        }
    }

    public void monthTriggerClick(){
        monthTrigger.click();
    }

    public void chooseMonth(String month) {
        String exMonth = monthTrigger.getText();

        if (month.equals(exMonth)) {
            String altMonth = month.equals("January") ? "May" : "April";
            WebElement selectMonth = driver.findElement(
                    By.xpath("//div[@role='presentation']//span[normalize-space()='" + altMonth + "']"));
            js.executeScript("arguments[0].scrollIntoView(true);", selectMonth);
            selectMonth.click();
        } else {
            WebElement selectMonth = driver.findElement(
                    By.xpath("//div[@role='presentation']//span[normalize-space()='" + month + "']"));
            js.executeScript("arguments[0].scrollIntoView(true);", selectMonth);
            selectMonth.click();
        }
    }

    public void chooseDay(int day){
        WebElement chooseDay = driver.findElement(By.xpath("//div[@role='dialog']//span[normalize-space()='"+day+"' and not(@aria-disabled='true')]"));
        chooseDay.click();
    }

    public void chooseState(String state) {

        String stateName = stateDropDown.getText();

        js.executeScript("arguments[0].scrollIntoView(true);", stateDropDown);
        stateDropDown.click();

        if (stateName.equals(state)) {
            // If same state is already selected, choose an alternate state
            String altState = state.equals("California") ? "Indiana" : "California";
            WebElement chooseState = driver.findElement(
                    By.xpath("//span[normalize-space()='" + altState + "']"));
            chooseState.click();

        } else {
            // Select the requested state
            WebElement chooseState = driver.findElement(
                    By.xpath("//span[normalize-space()='" + state + "']"));
            chooseState.click();
        }
    }
    public void enterZipCode(String zipCode){
        js.executeScript("arguments[0].scrollIntoView(true);", zipCodeField);
        zipCodeField.clear();
        zipCodeField.sendKeys(zipCode);
    }

    public void saveAndUpdateButtonClick() {
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", saveAndUpdateButton);
        saveAndUpdateButton.click();
    }

    public void updateFromPopUp() {
        wait.until(ExpectedConditions.visibilityOf(updateButtonFromPopUp));
        updateButtonFromPopUp.click();
    }
}

