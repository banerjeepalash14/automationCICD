package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class searchpagetest {

    WebDriver driver;
    searchpage page;

    @Test public void function()
    {
        driver=new ChromeDriver();
        driver.get("https://www.google.com/");
        page=new searchpage(driver);
        page.search("search");
    }
}
