package automationpratice2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class pagefactories

{

    WebDriver driver;

    @FindBy(xpath ="//input[@id=\"auth-username\"]")
    WebElement username;

    @FindBy(xpath="//input[@id=\"auth-password\"]")
    WebElement password;
    @FindBy(xpath="//button[@id=\"auth-login-btn\"]")
    WebElement button;

    public pagefactories(WebDriver driver)
    {

        this.driver=driver;
        PageFactory.initElements(driver,this);

    }
    public void setUsername(String us)
    {
        username.sendKeys(us);
    }
    public void setPassword(String pass)

    {
        password.sendKeys(pass);

    }
    public void click()
    {
        button.click();
    }

}

