package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import core.DriverFactory;
import core.DriverManager;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(retryAnalyzer = listeners.RetryAnalyzer.class)
    public void loginTest()  {
    	
    	
        LoginPage lp = new LoginPage();
        lp.login("enus12april@qasubway.com", "Mahesh@01");
      
    }
}
