package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class searchpage {
    WebDriver driver;
    By search= By.xpath("//textarea[@class='gLFyf']");
    public searchpage(WebDriver driver)
    {
        this.driver=driver;
    }
    public void search(String searches)
    {
        driver.findElement(search).sendKeys(searches);
    }
}
