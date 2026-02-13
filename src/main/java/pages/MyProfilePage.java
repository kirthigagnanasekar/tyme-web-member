package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

    public void dobFieldClick(){
        wait.until(ExpectedConditions.visibilityOf(dobField));
        dobField.click();
    }

    public void yearTriggerClick(){
        yearTrigger.click();
    }

    public void chooseYear(int year){
        WebElement selectYear = driver.findElement(By.xpath("//span[normalize-space()='"+year+"']"));
        js.executeScript("arguments[0].scrollIntoView(true);", selectYear);
        selectYear.click();
    }

    public void monthTriggerClick(){
        monthTrigger.click();
    }

    public void chooseMonth(String month){
        WebElement selectMonth = driver.findElement(By.xpath("//span[normalize-space()='"+month+"']"));
        js.executeScript("arguments[0].scrollIntoView(true);", selectMonth);
        selectMonth.click();
    }

    public void chooseDay(int day){
        WebElement chooseDay = driver.findElement(By.xpath("//div[@role='dialog']//span[normalize-space()='"+day+"' and not(@aria-disabled='true')]"));
        chooseDay.click();
    }

    public void chooseState(String state){
        js.executeScript("arguments[0].scrollIntoView(true);", stateDropDown);
        stateDropDown.click();
        WebElement chooseState = driver.findElement(By.xpath("//span[normalize-space()='"+ state +"']"));
        chooseState.click();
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

