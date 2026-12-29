package automationpratice1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class basepageradio {
    protected WebDriver driver;
    @BeforeMethod
   public void setup()
    {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-3");
    }
    @AfterMethod
    public  void teardown()
    {
        if(driver!=null)
        {
            driver.quit();
        }
    }
}
