package com.practicetestautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SuccessfulLoginPage extends BasePage {
    private By LogoutButton = By.linkText("Log out");

    public SuccessfulLoginPage(WebDriver driver) {
       super(driver);
    }

    public boolean isLogoutButtonDisplayed() {
        return isDisplayed(LogoutButton);
    }

   public void load()
    {
        waitForElement(LogoutButton);
    }

}

