package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class JobPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators with PageFactory
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "/html/body/div/div[1]/div[1]/header/div[2]/nav/ul/li[2]/span/i")
    private WebElement jobDropdown;

    @FindBy(xpath = "//ul[@class='oxd-dropdown-menu']/li[4]/a")
    private WebElement jobCategories;

    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addButton;

    @FindBy(xpath = "//div[@class='oxd-form-row']/div/div[2]/input")
    private WebElement jobNameInput;

    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[text()=' Yes, Delete ']")
    private WebElement confirmDeleteButton;

    public JobPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void addJob(String jobName) {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(jobDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(jobCategories)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        jobNameInput.sendKeys(jobName);
        saveButton.click();
    }

    public void deleteJob(String jobName) {
        deleteFromTable(jobName);
    }

    private void deleteFromTable(String value) {
        List<WebElement> rows = driver.findElements(
                By.xpath("//div[@class='oxd-table-body']//div[@role='row']")
        );

        for (WebElement row : rows) {
            if (row.getText().contains(value)) {
                row.findElement(By.xpath(".//i[contains(@class,'bi-trash')]")).click();
                wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();
                break;
            }
        }
    }
}
