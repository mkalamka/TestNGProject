package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class LoginPage extends BasePage {

    // 🔹 Locators (UNCHANGED ✅)
    By acceptCookies = By.xpath("//button[@id=\"onetrust-accept-btn-handler\"]");
    By profile = By.xpath("//img[@alt='profile sign in or join']");
    By survey = By.id("testing-survey-s3__action--close");
    By email = By.id("signInName");
    By password = By.xpath("//input[@id='password']");
    By loginBtn = By.xpath("//button[@id='next']");

    // 🔹 Handle Cookie Popup
    public void handleCookies() {
        try {
            List<WebElement> buttons = driver.findElements(acceptCookies);
            for (WebElement btn : buttons) {
                if (btn.isDisplayed()) {
                    btn.click();
                    System.out.println("Cookies accepted");
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("No cookie popup");
        }
    }

    // 🔹 Handle Survey Popup
    public void handleSurveyPopup() {
        try {
            click(survey); // using BasePage method
            System.out.println("Survey popup closed");
        } catch (Exception e) {
            System.out.println("Survey popup not displayed");
        }
    }

    // 🔹 Validate if user is on Login Page
    @Override
    public boolean isPageLoaded() {
        try {
            String title = driver.getTitle();
            System.out.println("Page Title: " + title);
            return title.equalsIgnoreCase("SUBWAY | SIGN IN");
        } catch (Exception e) {
            return false;
        }
    }

    // 🔹 Validate Login Success
    public boolean isLoginSuccessful() {
        try {
            System.out.println("Profile Displayed");
            return isDisplayed(profile); // BasePage method
        } catch (Exception e) {
            return false;
        }
    }

    // 🔹 Login Method
    public void login(String user, String pass) {

        handleCookies();

        click(profile); // BasePage method
        
        System.out.println("Profile Clicked");
        
        System.out.println("Survey Popup Display");

        handleSurveyPopup();
        
        // ✅ STEP 1: WAIT FOR REDIRECT URL
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(ExpectedConditions.urlContains("/auth/signin"));

        System.out.println("After redirect URL = " + driver.getCurrentUrl());
        

        // ✅ STEP 2: WAIT FOR EMAIL FIELD
        wait.until(ExpectedConditions.presenceOfElementLocated(email));
        

        //System.out.println(driver.findElements(By.id("signInName")).size());
        
        // Optional debug
        System.out.println("URL = " + driver.getCurrentUrl());
        

        type(email, user); // BasePage method

        type(password, pass); // BasePage method

        click(loginBtn); // BasePage method

        isOnLoginPage();

        isLoginSuccessful();
    }

    // 🔹 Existing method kept as-is
    public boolean isOnLoginPage() {
        try {
            String title = driver.getTitle();
            System.out.println("Page Title: " + title);
            return title.equalsIgnoreCase("SUBWAY | SIGN IN");
        } catch (Exception e) {
            return false;
        }
    }
}
 


































































//package pages;
//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//
//import utils.WaitUtils;
//
//public class LoginPage {
//
//    WebDriver driver;
//    
//    
//
//    By acceptCookies = By.xpath("//button[@id=\"onetrust-accept-btn-handler\"]");
//    By profile = By.xpath("//img[@alt='profile sign in or join']");
//    By survey = By.id("testing-survey-s3__action--close");
//    By email = By.id("signInName");
//    By password = By.xpath("//input[@id='password']");
//    By loginBtn = By.xpath("//button[@id='next']");
//
//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//    }
//    
//    // ✅ Handle Cookie Popup
//    public void handleCookies() {
//    	
//        try {
//            List<WebElement> buttons = driver.findElements(acceptCookies);
//            for (WebElement btn : buttons) {
//                if (btn.isDisplayed()) {
//                    btn.click();
//                    System.out.println("Cookies accepted");
//                    break;
//                }
//            }
//        } catch (Exception e) {
//            System.out.println("No cookie popup");
//        }
//    }
//    
//
//    // ✅ Handle Survey Popup
//    public void handleSurveyPopup() {
//        try {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//
//            WebElement closeBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(survey)
//            );
//
//            closeBtn.click();
//            System.out.println("Survey popup closed");
//
//        } catch (Exception e) {
//            System.out.println("Survey popup not displayed");
//        }
//    }
//    
//    
//    public void login(String user, String pass) {
//    	
//    	handleCookies();
//        
//        WaitUtils.waitForElement(driver, profile);
//        driver.findElement(profile).click();
//        
//        handleSurveyPopup();
//        
//        WaitUtils.waitForElement(driver, email);
//        driver.findElement(email).sendKeys(user);
//        
//        
//        WaitUtils.waitForElement(driver, password);
//        driver.findElement(password).sendKeys(pass);
//        
//        WaitUtils.waitForElement(driver, loginBtn);
//        driver.findElement(loginBtn).click();
//        
////        String title=driver.getTitle();
////        System.out.println(title);
////        Assert.assertEquals(title, "SUBWAY | SIGN IN");
//
//	}
//    
////    public boolean isOnLoginPage() {
////        try {
////            String title = driver.getTitle();
////            System.out.println("Page Title: " + title);
////            return title.equals("SUBWAY | SIGN IN");
////        } catch (Exception e) {
////            return false;
////        }
////    }
////
////	public boolean isLoginSuccessful() {
////		// TODO Auto-generated method stub
////		return false;
////	}
//}
