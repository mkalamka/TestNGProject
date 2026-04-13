package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import core.DriverFactory;
import core.DriverManager;

public class BaseTest {

    // ✅ Add this (VERY IMPORTANT)
    public String browserName;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {

        // Store browser name (used in listener + reports)
        this.browserName = browser;

        // Initialize driver
        DriverFactory.initDriver(browser);

        // Maximize window
        DriverManager.getDriver().manage().window().maximize();

        // Open application
        DriverManager.getDriver().get("https://swuat.test.subway.com/en-us/");
    }

    @AfterMethod
    public void tearDown() {

        // Quit driver safely
        DriverFactory.quitDriver();
    }
}







































//package core;
//
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Parameters;
//
//public class BaseTest {
//
//    @Parameters("browser")
//    @BeforeMethod
//    public void setup(String browser) {
//
//        // Initialize driver via factory
//        DriverFactory.initDriver(browser);
//
//        // Use DriverManager (ThreadLocal)
//        DriverManager.getDriver().manage().window().maximize();
//
//        // Open application
//        DriverManager.getDriver().get("https://swuat.test.subway.com/en-us/");
//    }
//
//    @AfterMethod
//    public void tearDown() {
//
//        // Quit driver safely
//        DriverFactory.quitDriver();
//    }
//}
