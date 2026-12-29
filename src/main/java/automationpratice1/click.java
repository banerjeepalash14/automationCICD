package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.io.IOException;

public class click {
    @Test
    public void doubleclick() throws IOException {
        WebDriver driver=null;
        try {

            driver = new ChromeDriver();
            driver.get("https://www.sreenidhirajakrishnan.com/practice#section-2");
            Actions action = new Actions(driver);
            WebElement A = driver.findElement(By.id("double-click-btn"));
            action.doubleClick(A).perform();

        } catch (RuntimeException e)
        {
            System.out.print(e);
        }
       finally {
            driver.quit();
        }
    }
}



