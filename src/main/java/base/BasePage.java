package base;

import java.util.List;
import org.openqa.selenium.*;
import core.DriverManager;
import utils.WaitUtils;
//import utils.WaitUtils;1

public abstract class BasePage {

    protected WebDriver driver;
    private WaitUtils waitUtils;

    public BasePage() {
        this.driver = DriverManager.getDriver();
    }

    // ✅ Lazy initialization
    private WaitUtils getWaitUtils() {
        if (waitUtils == null) {
            waitUtils = new WaitUtils(DriverManager.getDriver());
        }
        return waitUtils;
    }

    // 🔹 Click
    public void click(By locator) {
        getWaitUtils().waitForElementClickable(locator).click();
    }

    // 🔹 Type
    public void type(By locator, String value) {
        getWaitUtils().waitForElementVisible(locator).sendKeys(value);
    }

    // 🔹 Get Text
    public String getText(By locator) {
        return getWaitUtils().waitForElementVisible(locator).getText();
    }

    // 🔹 Is Displayed
    public boolean isDisplayed(By locator) {
        try {
            return getWaitUtils().waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // 🔹 Wait for element
    public void waitForElement(By locator) {
        getWaitUtils().waitForElementVisible(locator);
    }

    // 🔹 Handle multiple elements
    public void clickIfPresent(By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);
            for (WebElement el : elements) {
                if (el.isDisplayed()) {
                    el.click();
                    break;
                }
            }
        } catch (Exception e) {
            // ignore
        }
    }

    public abstract boolean isPageLoaded();
}