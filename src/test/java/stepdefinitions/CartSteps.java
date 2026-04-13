package stepdefinitions;

import io.cucumber.java.en.*;
import pages.*;
import utils.BaseClass;

public class CartSteps extends BaseClass {

    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

   
   
    @Given("user is on login page")
    public void openApp() {
        setup();
        loginPage = new LoginPage(driver);
    }

    @When("user logs in")
    public void login() {
        loginPage.login();
        loginPage.clickLogin();
    }
    @When("user adds a product to cart")
    public void addProduct() {
        productsPage = new ProductsPage(driver);
        productsPage.addProduct();
    }

    @When("user goes to cart")
    public void goToCart() {
        productsPage.goToCart();
    }

    @When("user clicks checkout")
    public void checkout() {
        cartPage = new CartPage(driver);
        cartPage.clickCheckout();
    }

    @When("user enters checkout details")
    public void enterDetails() {
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterDetails();
        checkoutPage.continueCheckout();
    }

    @Then("user completes the order")
    public void finish() {
        checkoutPage.finishOrder();
        tearDown();
    }
}
