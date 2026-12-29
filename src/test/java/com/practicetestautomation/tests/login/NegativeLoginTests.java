package com.practicetestautomation.tests.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeLoginTests {
    /*
Open page
Type username incorrectUser into Username field
Type password Password123 into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your username is invalid!
*/
    @Test
    public void incorrectUsernameTest() {
        System.setProperty("webdriver.edge.driver","src/main/resources/msedgedriver.exe"); // for manually setting up for
        // edge browser-click on resources and right click on msedgedriver and copy path from resources ->path from content route
        WebDriver driver = new ChromeDriver();
        //open page
        driver.get("https://practicetestautomation.com/practice-test-login/");
        //type student in username field
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("incorrectUser");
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

        WebElement errorMessage=driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessage.isDisplayed());

        String expectedErrorMesssage="Your username is invalid!";
        String actualErrorMesssage=errorMessage.getText();
        Assert.assertEquals(actualErrorMesssage, expectedErrorMesssage);

        driver.quit();


    }
    @Test
    public void incorrectPassword()
    {
        System.setProperty("webdriver.edge.driver","src/main/resources/msedgedriver.exe");
        WebDriver driver = new ChromeDriver();
        //open page
        driver.get("https://practicetestautomation.com/practice-test-login/");
        //type student in username field
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("student");
        //type Password123 in the password field
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("Qwerty@123");
        //submitbutton
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        WebElement errorMessagepass=driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessagepass.isDisplayed());

        String expectedErrorMesssagepass="Your password is invalid!";
        String actualErrorMesssagepass=errorMessagepass.getText();
        Assert.assertEquals(actualErrorMesssagepass, expectedErrorMesssagepass);

        driver.quit();
    }


}

