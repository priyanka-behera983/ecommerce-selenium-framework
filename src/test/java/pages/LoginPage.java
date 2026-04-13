package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

public class LoginPage {

    WebDriver driver;

    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login() {
        driver.findElement(username).sendKeys(ConfigReader.getProperty("username"));
        driver.findElement(password).sendKeys(ConfigReader.getProperty("password"));
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }
}