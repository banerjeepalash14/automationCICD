package com.practicetestautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    protected By unameInput= By.id("username");
    protected By pwInput= By.id("password");
    protected By submitButton=  By.id("submit");
    protected By errorMessage=  By.id("error");

   public LoginPage(WebDriver driver) {
       super(driver); //calling the constructor of the webpage
   }

   public void visit()
   {
      super.visit("https://practicetestautomation.com/practice-test-login/");
   }

   public void uEnter(String username) {
      driver.findElement(unameInput).sendKeys(username);
   }

    public void pEnter(String password) {
      driver.findElement(pwInput).sendKeys(password);
    }

    public void clickSubmitButton() {
        driver.findElement(submitButton).click();
    }

   public SuccessfulLoginPage executeLogin(String uname, String pw) { // return new instance of successful login page
        uEnter(uname);
        pEnter(pw);
        clickSubmitButton();
        return new SuccessfulLoginPage(driver);
   }

   public String getErrorMessage()
   {
       WebElement errorMessageElement= waitForElement(errorMessage); // return error message element
       return errorMessageElement.getText();
   }

}
