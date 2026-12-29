package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class radio {
    @Test
    public void ra()
    {



        WebDriver driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-3");
        WebElement r1= driver.findElement(By.xpath("//label[@for=\"radio-1\"]"));
        r1.click();
         WebElement expectedtest= driver.findElement(By.xpath("//p[@data-testid=\"radio-result\"]"));
        String expected=expectedtest.getText();
        String actual="Selected: one";
        Assert.assertEquals(actual,expected,"no text found");


    }
}

