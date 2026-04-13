//package core;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.edge.EdgeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//
//public class DriverFactory {
//
//    // Initialize driver based on browser
//    public static void initDriver(String browser) {
//
//        WebDriver driver = null;
//
//        if (browser.equalsIgnoreCase("chrome")) {
//
//            ChromeOptions options = new ChromeOptions();
//            options.addArguments("--headless=new");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--window-size=1920,1080");
//
//            driver = new ChromeDriver(options);
//
//        } else if (browser.equalsIgnoreCase("edge")) {
//
//            EdgeOptions options = new EdgeOptions();
//            options.addArguments("--headless=new");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--disable-dev-shm-usage");
//
//            driver = new EdgeDriver(options);
//
//        } else if (browser.equalsIgnoreCase("firefox")) {
//
//            FirefoxOptions options = new FirefoxOptions();
//            options.addArguments("--headless");
//
//            driver = new FirefoxDriver(options);
//
//        } else {
//
//            throw new RuntimeException("Browser not supported: " + browser);
//        }
//
//        // Store driver in ThreadLocal
//        DriverManager.setDriver(driver);
//    }
//
//    // Get Driver
//    public static WebDriver getDriver() {
//        return DriverManager.getDriver();
//    }
//
//    // Quit Driver
//    public static void quitDriver() {
//
//        if (DriverManager.getDriver() != null) {
//            DriverManager.getDriver().quit();
//            DriverManager.unload();
//        }
//    }
//}




package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    // Initialize driver based on browser
    public static void initDriver(String browser) {

        WebDriver driver = null;

        if (browser.equalsIgnoreCase("chrome")) {
        	
        	            ChromeOptions options = new ChromeOptions();
        	            options.addArguments("--incognito");
        	            options.addArguments("--headless=new");
        	            options.addArguments("--window-size=1920,1080");  // ⭐ CRITICAL FIX
        	            options.addArguments("--start-maximized");
        	            options.addArguments("--no-sandbox");
        	            options.addArguments("--disable-dev-shm-usage");
        	            options.addArguments("--disable-blink-features=AutomationControlled");
        	            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        	            options.setExperimentalOption("useAutomationExtension", false);
            	        driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();

        } else {
            throw new RuntimeException("Browser not supported: " + browser);
        }

        // Store driver in ThreadLocal
        DriverManager.setDriver(driver);
    }

    // Get Driver
    public static WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    // Quit Driver
    public static void quitDriver() {

        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.unload(); // very important for parallel
        }
    }
}