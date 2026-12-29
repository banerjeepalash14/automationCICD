package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class searchpagefactory {

    WebDriver driver;
    @FindBy(xpath = "//textarea[@class='gLFyf']")
    WebElement search;

    public searchpagefactory(WebDriver driver)


    {
        this.driver=driver;
        PageFactory.initElements(driver, this);

    }

    public void function(String se) {
        search.sendKeys(se);
    }
}




