package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class modals {

    @Test
    public void function() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-10");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        WebElement modal = driver.findElement(By.xpath("//button[@aria-label=\"Open modal\"]"));

        modal.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        //WebElement close = driver.findElement(By.xpath("//button[@aria-label=\"Close modal\"]"));
        WebElement close1=driver.findElement(By.cssSelector("button[aria-label=\"Close modal\"]"));
        close1.click();
    }
}

