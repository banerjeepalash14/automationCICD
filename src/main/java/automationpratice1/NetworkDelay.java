package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class NetworkDelay {

    @Test
    public void statle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-24");

        WebElement button = driver.findElement(By.xpath("//button[@aria-label=\"Trigger network call\"]"));
        button.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        //WebElement text=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@data-testid=\"network-result\"]")));

        WebElement text=driver.findElement(By.xpath("//*[contains(text(),\"Response received\")]"));
         String result=text.getText();
         String actual="Response received";
        Assert.assertEquals(actual,result,"text is not displayed");
        //Assert.assertTrue(text.isDisplayed());


    }
}

