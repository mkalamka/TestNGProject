package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utils.ExtentManager;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        Object testClass = result.getInstance();
        String browser = ((BaseTest) testClass).browserName;

        String testName = result.getMethod().getMethodName();

        // Add browser name in report
        ExtentManager.createTest(testName + " [" + browser + "]");
        ExtentManager.getTest().info("Running on browser: " + browser);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Object testClass = result.getInstance();
        String browser = ((BaseTest) testClass).browserName;

        String screenshotPath = ScreenshotUtils.captureScreenshot(
                result.getMethod().getMethodName() + "_" + browser
        );

        ExtentManager.getTest().fail("Test Failed on browser: " + browser);
        ExtentManager.getTest().fail(result.getThrowable());

        try {
            ExtentManager.getTest().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        ExtentManager.getInstance().flush();
    }
}














































//package listeners;
//
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//import com.aventstack.extentreports.*;
//import reports.ExtentManager;
//import utils.ScreenshotUtils;
//
//public class TestListener implements ITestListener {
//
//    ExtentReports extent = ExtentManager.getInstance();
//    ExtentTest test;
//
//    public void onTestStart(ITestResult result) {
//        test = extent.createTest(result.getName());
//    }
//
//    public void onTestFailure(ITestResult result) {
//        String path = ScreenshotUtils.captureScreenshot(result.getName());
//        test.fail(result.getThrowable());
//        try {
//            test.addScreenCaptureFromPath(path);
//        } catch (Exception e) {}
//    }
//
//    public void onFinish(org.testng.ITestContext context) {
//        extent.flush();
//    }
//}
