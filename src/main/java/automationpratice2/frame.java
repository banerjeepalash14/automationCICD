package automationpratice2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class frame {
    WebDriver driver;
    @Test
    public  void function()
    {
        driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-11");
        WebElement iframe= driver.findElement(By.xpath("//iframe[@data-testid=\"practice-iframe\"]"));
        driver.switchTo().frame(iframe);
        WebElement input=driver.findElement(By.xpath("//input[@id=\"iframe-input\"]"));
        WebElement button=driver.findElement(By.xpath("//button[@id=\"iframe-btn\"]"));
        input.sendKeys("palash");
        button.click();
    }
}
