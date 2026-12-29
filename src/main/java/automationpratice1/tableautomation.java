package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class tableautomation {
    @Test
    public void function() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-8");
        WebElement table = driver.findElement(By.xpath("//input[@aria-label=\"Table search\"]"));
        table.sendKeys("Gita");
    }
}

