package GooglePageAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class logintest1 {


    @Test public void function()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com/");
        WebElement googlesearch= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        googlesearch.sendKeys("search");



    }

    @Test public void function1()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com/");
        WebElement googlesearch= driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        googlesearch.sendKeys("ltm");



    }




}


