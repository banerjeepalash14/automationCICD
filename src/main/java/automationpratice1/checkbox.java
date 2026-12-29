package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class checkbox
{

    @Test
    public void radio()
    {



        WebDriver driver=new ChromeDriver();
            driver.get("https://www.sreenidhirajakrishnan.com/practice#section-3");
            WebElement r1= driver.findElement(By.xpath("//label[@for=\"radio-1\"]"));
                    r1.click();

}
}

