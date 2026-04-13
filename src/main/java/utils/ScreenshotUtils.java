package utils;

import org.openqa.selenium.*;

import core.DriverFactory;

import java.io.File;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtils {

    public static String captureScreenshot(String testName) {
        String path = "reports/screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            FileUtils.copyFile(src, dest);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return path;
    }
}
