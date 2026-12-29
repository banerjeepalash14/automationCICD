package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class StaleElementSimulation {

    @Test
    public void statle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-22");
        WebElement button = driver.findElement(By.xpath("//button[@aria-label=\"Refresh stale element\"]"));
        button.click();


    }
}