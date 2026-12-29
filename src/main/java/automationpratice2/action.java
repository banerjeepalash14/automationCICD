package automationpratice2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.io.IOException;

public class action {

    @Test
    public void function() throws IOException {
        WebDriver driver=null;
        try {
        driver = new ChromeDriver();
            driver.get("https://www.sreenidhirajakrishnan.com/practice#section-2");
            Actions action = new Actions(driver);
            WebElement click = driver.findElement(By.xpath("//button[@aria-label=\"Double click button\"]"));
            action.doubleClick(click).perform();


        } catch (RuntimeException e) {
            System.out.println(e);
        }
        finally {
            driver.close();
        }
    }
}
