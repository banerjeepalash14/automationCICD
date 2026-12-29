package FlipkartPageAutomation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FlipkartPage {
    WebDriver driver;
    WebDriverWait wait;

    private By enterMobileNo= By.xpath("//div[@class='sGuo7w NsXjXN']//input[@class='xkp9Hl ZvCKfk']");
    private By requestOTP= By.xpath("//div[@class='UgcHCN']//button[@class='WHahJn UejJtu sz5klr']");
    private By verify= By.xpath("//div[@class='UgcHCN']//button[@class='WHahJn UejJtu sz5klr']");
    private By idVisible= By.xpath("//span[contains(@class,'v1zwn27') and text()='SOHOM']");
    private By clickMobile= By.xpath("//div[contains(@class,'r-dnmrzs') and normalize-space()='Mobiles']");
    private By clickSamsung= By.xpath("//div[normalize-space()='Samsung']");
    private By clickS26UltraMob= By.xpath("//img[@src='https://rukminim2.flixcart.com/fk-p-flap/800/1140/image/440f4166b4b451a0.jpg?q=90']");
    private By clickSamsungFirstColour= By.xpath("//a[@href='samsung-galaxy-s26-ultra-5g-cobalt-violet-256-gb']");

    public FlipkartPage(WebDriver driver) //constructor
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(35));
    }

    public void openFlipkart() { //method for opening google
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
    }

    public void enterMobile()
    {
        WebElement enterMobile = wait.until(ExpectedConditions.elementToBeClickable(enterMobileNo));
        enterMobile.sendKeys("8334894412");
    }

    public void requestOTP()
    {
        WebElement clickRequestOTP= driver.findElement(requestOTP);
        clickRequestOTP.click();
        System.out.println("Enter the OTP Manually");
    }

    public void verifyOTP()
    {
        WebElement verifyOTP= wait.until(ExpectedConditions.elementToBeClickable(verify));
        verifyOTP.click();
        System.out.println("Verify button clicked");
    }

    public void idVisible()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(idVisible));
        System.out.println("Login Successful");
    }

    public void clickMobile()
    {
        wait.until(ExpectedConditions.elementToBeClickable(clickMobile));
        System.out.println("Mobiles Button is clicked");
    }

    public void clickSamsung()
    {
        WebElement clickSamsungMob= wait.until(ExpectedConditions.elementToBeClickable(clickSamsung));
        clickSamsungMob.click();
    }

    public void clickSamsung26Mobile()
    {
        WebElement clickS26Ultra= wait.until(ExpectedConditions.elementToBeClickable(clickS26UltraMob));
        clickS26Ultra.click();
        System.out.println("Samsung S26 ultra button is clicked");
    }

    public void clickSamsungFirstColor()
    {
        WebElement clickFirstSamsungColourRes= wait.until(ExpectedConditions.elementToBeClickable(clickSamsungFirstColour));
        clickFirstSamsungColourRes.click();
        System.out.println("The Black coloured Samsung is clicked");
    }


}
