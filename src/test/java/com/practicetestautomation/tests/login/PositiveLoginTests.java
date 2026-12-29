package com.practicetestautomation.tests.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PositiveLoginTests {
    @Test
    public void testloginFunctionality() {
        WebDriver driver = new ChromeDriver(); //firefox browser session
        //open page
        driver.get("https://practicetestautomation.com/practice-test-login/");
        //type student in username field
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("student");
        //type Password123 in the password field
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("Password123");
        //submitbutton
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //check whether the actual URL matches with the expected URL



        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        String currentURL = driver.getCurrentUrl();
        Assert.assertEquals(currentURL,expectedURL);

        //verifies new page contains expected text-congratulation students. you logged successfully
        String expectedMessage = "Congratulations student. You successfully logged in!";
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains(expectedMessage));

        WebElement logout_button= driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logout_button.isDisplayed()); // verify logout button is displayed in the page
        driver.quit();
    }
}
