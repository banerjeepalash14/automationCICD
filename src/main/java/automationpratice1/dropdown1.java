package automationpratice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class dropdown1 {
    @Test
    public void select() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-4");
        WebElement element = driver.findElement(By.xpath("//select[@name=\"multi-select\"]"));
        Select dropdown = new Select(element);
        if (dropdown.isMultiple()) {
            dropdown.selectByIndex(3);
            dropdown.selectByIndex(0);
            //WebElement option=dropdown.getFirstSelectedOption();
            //String text=option.getText();
            //System.out.println(text);
            WebElement option = dropdown.getFirstSelectedOption();

                String text = option.getText();
                System.out.println(text);
            }

        }
    }


