package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class inhertiancejava extends basepageradio{


    @Test
    public void function()
    {
        WebElement r1= driver.findElement(By.xpath("//label[@for=\"radio-1\"]"));
        r1.click();
        WebElement expectedtest= driver.findElement(By.xpath("//p[@data-testid=\"radio-result\"]"));
        String expected=expectedtest.getText();
        String actual="Selected: one";
        Assert.assertEquals(actual,expected,"no text found");
    }
}
