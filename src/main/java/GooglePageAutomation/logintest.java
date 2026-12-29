package GooglePageAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class logintest {

    @Parameters({"searches"})
    @Test(groups = {"negative"})
    public void function(String search1)
    {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("headless");
        options.addArguments("window-size=1920,1080"); // Recommended to avoid layout issues
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com/");
        WebElement googlesearch= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        googlesearch.sendKeys(search1);



    }

@Parameters({"searches1"})
@Test(groups = {"positive"})
    public void function1(String search1)
    {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("headless");
        options.addArguments("window-size=1920,1080"); // Recommended to avoid layout issues

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com/");
        WebElement googlesearch= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        googlesearch.sendKeys(search1);



    }




}
