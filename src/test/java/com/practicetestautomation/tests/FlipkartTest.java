package com.practicetestautomation.tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;

public class FlipkartTest
{
    @Test
    public void test()
    {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.flipkart.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        try
        {
            WebElement enterEmail = wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//div[@class='sGuo7w NsXjXN']//input[@class='xkp9Hl ZvCKfk']")));
            enterEmail.sendKeys("8334894412");

            WebElement clickRequestOTP= driver.findElement
                    (By.xpath("//div[@class='UgcHCN']//button[@class='WHahJn UejJtu sz5klr']"));
            clickRequestOTP.click();
            System.out.println("Enter the OTP Manually");

            WebElement verify = wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//button[text()='Verify']")));
            verify.click();
            System.out.println("Verify button clicked");

            wait.until(ExpectedConditions.visibilityOfElementLocated
                    (By.xpath("//span[contains(@class,'v1zwn27') and text()='SOHOM']")));
            System.out.println("Login Successful");

            WebElement clickMobile = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(@class,'r-dnmrzs') and normalize-space()='Mobiles']")));
            clickMobile.click();
            System.out.println("Mobiles Button is clicked");

            WebElement clickSamsung = wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//div[normalize-space()='Samsung']")));
            clickSamsung.click();
            System.out.println("Samsung button is clicked");

            WebElement clickS25Edge = wait.until(ExpectedConditions.elementToBeClickable(
                    (By.linkText("//img[@src=https://rukminim2.flixcart.com/fk-p-flap/490/700/image/41257ac01a75316e.jpg?q=90']"))));
            clickS25Edge.click();
            System.out.println("Samsung S25 Edge button is clicked");

            WebElement clickFirstSamsungColour = wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//div[contains(@class,'_1psv1zeb9 _1psv1ze0 _7dzyg24v']")));
            clickFirstSamsungColour.click();
            System.out.println("The White coloured Samsung is clicked");

            
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            driver.quit();
        }
    }
}