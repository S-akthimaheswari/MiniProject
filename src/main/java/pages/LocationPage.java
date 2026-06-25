package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import utils.ExcelUtil;

public class LocationPage {

    WebDriver driver;
    WebDriverWait wait;

    // Navigation
    @FindBy(xpath = "//nav[@class='oxd-topbar-body-nav']/ul/li[3]/span")
    private WebElement organizationMenu;

    @FindBy(xpath = "//ul[@class='oxd-dropdown-menu']/li[2]")
    private WebElement locationsOption;

    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addButton;

    // Form fields
    @FindBy(xpath = "//label[text()='Name']/following::input[1]")
    private WebElement nameInput;

    @FindBy(xpath = "//label[text()='Name']/following::input[2]")
    private WebElement cityInput;

    @FindBy(xpath = "//label[text()='Name']/following::input[3]")
    private WebElement stateInput;

    @FindBy(xpath = "//label[text()='Name']/following::input[4]")
    private WebElement zipInput;

    @FindBy(xpath = "//label[text()='Country']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
    private WebElement countryDropdown;

    @FindBy(xpath = "//div[@role='option']//span[text()='India']")
    private WebElement countryIndiaOption;

    @FindBy(xpath = "//label[text()='Name']/following::input[5]")
    private WebElement phoneInput;

    @FindBy(xpath = "//label[text()='Name']/following::input[6]")
    private WebElement faxInput;

    @FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[7]/div/div[2]/textarea")
    private WebElement addressTextarea;

    @FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[8]/div/div[2]/textarea")
    private WebElement notesTextarea;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[text()=' Yes, Delete ']")
    private WebElement confirmDeleteButton;

    public LocationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void addLocation() {
        // Read from Excel
        String name = ExcelUtil.getData("Location", 1, 0);
        String city = ExcelUtil.getData("Location", 1, 1);
        String state = ExcelUtil.getData("Location", 1, 2);
        String zip = ExcelUtil.getData("Location", 1, 3);
        String phone = ExcelUtil.getData("Location", 1, 4);
        String fax = ExcelUtil.getData("Location", 1, 5);
        String address = ExcelUtil.getData("Location", 1, 6);
        String notes = ExcelUtil.getData("Location", 1, 7);

        // Navigation
        wait.until(ExpectedConditions.elementToBeClickable(organizationMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(locationsOption)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        // Fill form
        wait.until(ExpectedConditions.visibilityOf(nameInput)).sendKeys(name);
        cityInput.sendKeys(city);
        stateInput.sendKeys(state);
        zipInput.sendKeys(zip);

        countryDropdown.click();
        wait.until(ExpectedConditions.elementToBeClickable(countryIndiaOption)).click();

        phoneInput.sendKeys(phone);
        faxInput.sendKeys(fax);
        addressTextarea.sendKeys(address);
        notesTextarea.sendKeys(notes);

        // Save
        saveButton.click();
    }

    public void deleteLocation(String name) {
        List<WebElement> cards = driver.findElements(
                By.xpath("//div[contains(@class,'oxd-table-card')]")
        );

        for (WebElement card : cards) {
            if (card.getText().contains(name)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", card);
                card.findElement(By.xpath(".//i[contains(@class,'bi-trash')]")).click();
                wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();
                break;
            }
        }
    }
}
