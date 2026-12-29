package automationpratice2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class paralleltest {

private WebDriver driver;
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public  void setup(String browser)
    {
        switch (browser.toLowerCase())
        {
            case "chrome":
            driver=new ChromeDriver();
            break;

            case "firefox":
                driver=new FirefoxDriver();
                break;
            default:
                driver=new ChromeDriver();
                break;
        }
        driver.get("https://www.google.com/");

    }
    @AfterMethod
    public  void tear()
    {
        driver.quit();
    }
    @Test
    public void function()
    {
        WebElement search=driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        search.sendKeys("search");
    }
}
