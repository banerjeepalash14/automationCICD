package automationpratice2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class multiselect {
    WebDriver driver;

    /*public void select() {
         driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-4");
        WebElement element = driver.findElement(By.xpath("//select[@name=\"multi-select\"]"));
        Select dropdown = new Select(element);
        if (dropdown.isMultiple()) {
            dropdown.selectByVisibleText("Java");
            dropdown.selectByIndex(2);
            List<WebElement> option = dropdown.getAllSelectedOptions();
            for (WebElement options : option) {
                System.out.print(options.getText());
            }
        }*/
    @Test
    public  void function()
    {
        driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-4");
        WebElement element=driver.findElement(By.xpath("//select[@aria-label=\"Standard select\"]"));
        Select drop=new Select(element);
        List<WebElement> option=drop.getOptions();
        int size=option.size();
        drop.selectByIndex(size-1);


    }
}
