package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;

public class LoginDBValidationTest {

    @Test
    public void validateUsernameFromUIAndDB() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Browser setup
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Login with valid SauceDemo user
            String loginUsername = "standard_user";

            driver.findElement(By.id("user-name")).sendKeys(loginUsername);
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Validate login success from UI
            String pageTitle = driver.findElement(By.className("title")).getText();
            Assert.assertEquals(pageTitle, "Products", "Login failed!");

            // Get username from DB
            con = DBConnection.getConnection();
            stmt = con.createStatement();

            rs = stmt.executeQuery(
                    "SELECT username FROM users WHERE username='kaju'"
            );

            String dbUsername = "";

            if (rs.next()) {
                dbUsername = rs.getString("username");
            }

            // Compare DB username with expected test data
            Assert.assertEquals(dbUsername, "kaju", "DB username mismatch!");

            System.out.println("SauceDemo login successful.");
            System.out.println("Database validation successful. Username: " + dbUsername);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        } finally {
            // Close DB resources
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Close browser
            driver.quit();
        }
    }
}