package automationpratice2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.Set;

public class window {

    @Test
    public void function()throws IndexOutOfBoundsException
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-20");
        String mainwindowhandle= driver.getWindowHandle();
        WebElement button=driver.findElement(By.xpath("//button[@aria-label=\"Open new window\"]"));
        button.click();
        Set<String> allhandles= driver.getWindowHandles();

        //String handle;

        for(String handle:allhandles)
        {
            if(!handle.equals(mainwindowhandle))
            {
                driver.switchTo().window(handle);
                driver.getTitle();
                break;
            }
        }
        driver.switchTo().window(mainwindowhandle);
    }
}
