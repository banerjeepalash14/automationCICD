package com.practicetestautomation.tests.login;
import com.practicetestautomation.pageobjects.LoginPage;
import com.practicetestautomation.pageobjects.SuccessfulLoginPage;
import com.practicetestautomation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(groups={"positive","regression","smoke"})
    public void testLoginFunctionality() {
       logger.info("Starting testLoginFunctionality");
        LoginPage loginPage=new LoginPage(driver);
        loginPage.visit();
        SuccessfulLoginPage successfulLoginpage = loginPage.executeLogin("student","Password123");
        successfulLoginpage.load();
        logger.info("verify the login functionality");
        Assert.assertEquals(successfulLoginpage.getCurrentURL(),"https://practicetestautomation.com/logged-in-successfully/");
        Assert.assertTrue(successfulLoginpage.getPageSource().contains("Congratulations student. You successfully logged in!"));
        Assert.assertTrue(successfulLoginpage.isLogoutButtonDisplayed());
    }

    @Parameters({"username","password","expectedErrorMessage"})
    @Test(groups={"negative","regression"})
    public void negativeLoginTest(String username,String password,String expectedErrorMessage) {
        logger.info("Starting negativeLoginTest");
        LoginPage lp=new LoginPage(driver);
        lp.visit();
        lp.executeLogin(username,password);
        Assert.assertEquals(lp.getErrorMessage(),expectedErrorMessage);
    }
}