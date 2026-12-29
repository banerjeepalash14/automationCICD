package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class windowhandle {
    @Test
    public void hande() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-20");

        String mainwindowhandle = driver.getWindowHandle();
        WebElement button = driver.findElement(By.xpath("//button[@aria-label=\"Open new window\"]"));
        button.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        Set<String> windowhandles = driver.getWindowHandles();
        for (String handle : windowhandles) {

            if (!handle.equals(mainwindowhandle)) {
                driver.switchTo().window(handle);
                System.out.print(driver.getTitle());
                driver.close();


            }


        }
    }
}
