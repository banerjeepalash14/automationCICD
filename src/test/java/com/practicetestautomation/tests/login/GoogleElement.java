package com.practicetestautomation.tests.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;

public class GoogleElement {
    @Test
    public void GoogleTest(){
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
        try {
            WebElement searchBox = wait.until
                    (ExpectedConditions.visibilityOfElementLocated(By.id("APjFqb")));
            searchBox.sendKeys("Capgemini");
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));
System.out.println("The element has appeared in search box");

         WebElement fourthElement;
            fourthElement= wait.until
                    (ExpectedConditions.elementToBeClickable
                            (By.xpath("//div[@class='OBMEnb']//ul[@role='listbox']//li[@role='presentation'][4]")));
            String suggestionText=fourthElement.getText();
            fourthElement.click();
            System.out.println("The 4th element was clicked: "+suggestionText);
            wait.until(ExpectedConditions.titleContains("Capgemini"));
            System.out.println("Successfully loaded page. New Title: " + driver.getTitle());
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
