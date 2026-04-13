package utils;

import org.openqa.selenium.*;
import java.io.File;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String name) {

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File("screenshots/" + name + ".png");
            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}