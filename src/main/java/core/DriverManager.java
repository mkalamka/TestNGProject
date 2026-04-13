package core;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    // ThreadLocal to store driver per thread
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Get Driver
    public static WebDriver getDriver() {
        return driver.get();
    }

    // Set Driver
    public static void setDriver(WebDriver driverInstance) {
        driver.set(driverInstance);
    }

    // Remove Driver (cleanup)
    public static void unload() {
        driver.remove();
    }
}
