package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import utils.ScreenshotUtil;

public class SkillsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Navigation
    @FindBy(xpath = "//span[text()= 'Qualifications ']/i")
    private WebElement qualificationsMenu;

    @FindBy(xpath = "//a[text()='Skills']/parent::li")
    private WebElement skillsOption;

    // Buttons
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
    private WebElement addButton;

    @FindBy(xpath = "//button[text()=' Save ']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[text()=' Yes, Delete ']")
    private WebElement confirmDeleteButton;

    // Form fields
    @FindBy(xpath = "//label[text()='Name']/parent::div/following-sibling::div/input")
    private WebElement skillNameInput;

    @FindBy(xpath = "//textarea")
    private WebElement descriptionTextarea;

    public SkillsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void addSkill(String skill) {
        wait.until(ExpectedConditions.elementToBeClickable(qualificationsMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(skillsOption)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        wait.until(ExpectedConditions.visibilityOf(skillNameInput)).sendKeys(skill);
        descriptionTextarea.sendKeys("Demo Skill Description");

        saveButton.click();
        ScreenshotUtil.capture(driver, "Skill_Added");
    }

    public void deleteSkill(String skill) {
        List<WebElement> rows = driver.findElements(
                By.xpath("//div[@class='oxd-table-body']//div[@role='row']")
        );

        for (WebElement row : rows) {
            if (row.getText().contains(skill)) {
                ScreenshotUtil.capture(driver, "Skill_Before_Delete");

                row.findElement(By.xpath(".//i[contains(@class,'bi-trash')]")).click();
                wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();

                wait.until(ExpectedConditions.invisibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'oxd-loading-spinner')]")
                ));

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='oxd-table-body']")
                ));

                ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
                ScreenshotUtil.capture(driver, "Skill_After_Delete");
                break;
            }
        }
    }
}
