package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtil;
import utils.DriverFactory;

public class Hooks {

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            ScreenshotUtil.captureScreenshot(DriverFactory.getDriver(), scenario.getName());
        }

        DriverFactory.getDriver().quit();
    }
}