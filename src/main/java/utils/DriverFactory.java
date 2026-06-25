package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;
public class DriverFactory {

    public static WebDriver initDriver(String browser) {

        WebDriver driver;

        if (browser.equalsIgnoreCase("edge")) {

            System.setProperty("webdriver.edge.driver",
                    "C:\\Users\\2497749\\Downloads\\edgedriver_win64\\msedgedriver.exe");

            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return driver;
    }
}