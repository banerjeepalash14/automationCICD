package automationpratice2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class pagefactorytest {

    WebDriver driver;
    pagefactories f;
    @Test
    public void function()
    {
        driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-21");
        f=new pagefactories(driver);
        f.setUsername("admin");
        f.setPassword("admin123");
        f.click();
    }
}
