package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class dropdown {
    @Test
    public void select()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-4");
        WebElement button=driver.findElement(By.xpath("//button[@aria-label=\"Custom dropdown toggle\"]"));
        button.click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       List<WebElement> options=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@data-testid=\"custom-dropdown-menu\"]/li")));
        String expected="Alpha";
        for(WebElement option:options)
        {
            if(option.getText().equals(expected))
            {
                option.click();
                System.out.print(expected);
              break;
            }
        }
        driver.quit();

    }
}
