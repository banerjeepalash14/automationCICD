package automationpratice1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class alert {
    WebDriver driver=null;

    @Test
    public void alertaccept() {

        WebElement element = driver.findElement(By.id("alert-btn"));
        element.click();

        Alert alert = driver.switchTo().alert();
        alert.accept();



    }
    @Test
    public void alertdismiss()
    {
        driver=new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-9");
        WebElement alertdismiss=driver.findElement(By.id("confirm-btn"));
        alertdismiss.click();
        Alert alert = driver.switchTo().alert();
        alert.dismiss();

    }

}
