package GooglePageAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class googlesearch {
    @Test
    public void function() throws IOException
    {
        try
        {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com/");
        WebElement search=driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        search.sendKeys("search");
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

        WebElement search1= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label=\"search voter\"]")));

        //search1.click();
        String name=search1.getText();
        System.out.print(name);

    } catch (Exception e) {
            throw new RuntimeException(e);
        }
}}
