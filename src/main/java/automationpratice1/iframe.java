package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class iframe {
    @Test
    public void frame()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-11");
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement iframe= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//iframe[@title='practice-iframe']")));
         driver.switchTo().frame(iframe);
        WebElement frame= driver.findElement(By.xpath("//input[@placeholder=\"type in iframe\"]"));
        frame.sendKeys("palash");
        WebElement submit= driver.findElement(By.id("iframe-btn"));
        submit.click();

    }
}
