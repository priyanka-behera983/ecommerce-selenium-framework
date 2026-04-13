package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.BaseClass;

public class LoginSteps extends BaseClass {

    LoginPage loginPage;

    @Given("user logs into application")
    public void login() {

        System.out.println("Step 1: setup");
        setup();

        loginPage = new LoginPage(driver);

        System.out.println("Step 2: login");
        loginPage.login();

        System.out.println("Step 3: click");
        loginPage.clickLogin();
    }
}