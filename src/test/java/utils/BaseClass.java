package utils;

import org.openqa.selenium.WebDriver;
import java.time.Duration;

public class BaseClass {

    public static WebDriver driver;

    public void setup() {

        driver = DriverFactory.initDriver();

        // wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // open URL
        driver.get(ConfigReader.getProperty("url"));
    }

    public void tearDown() {
        driver.quit();
    }
}