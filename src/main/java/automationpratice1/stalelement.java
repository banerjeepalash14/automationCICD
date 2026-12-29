package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class stalelement {
    @Test
    public  void statle()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-22");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement stale=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id=\"network-btn\"]")));
        stale.click();
        WebElement contain= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()=\"Response received\"]")));
        Assert.assertTrue(contain.isDisplayed());
    }
}
