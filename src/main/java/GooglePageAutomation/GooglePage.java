package GooglePageAutomation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GooglePage {
    WebDriver driver;
    WebDriverWait wait;

    //Locators:
    private By searchBox = By.id("ti6dpd");
    private By suggestionListBox = By.xpath("//ul[@role='listbox']");
    private By fourthSuggestion =
            By.xpath("//div[@class='OBMEnb']//ul[@role='listbox']//li[@role='presentation'][4]");

    public GooglePage(WebDriver driver) //constructor
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(35));
    }

    public void openGoogle() { //method for opening google
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
    }

    public void enterSearchText(String text)
    {
        WebElement searchboxtext= wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchboxtext.sendKeys(text);
    }

    public void waitForSuggestion()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionListBox));
        System.out.println("The element has appeared in the search box");
    }

    public void clickFourthSuggestion()
    {
      WebElement fourthElement = wait.until(ExpectedConditions.elementToBeClickable(fourthSuggestion));
        String suggestiveText= fourthElement.getText();
        fourthElement.click();
        System.out.println("The fourth Element was clicked:" +suggestiveText);
    }

    public void waitForTitle(String title)
    {
        wait.until(ExpectedConditions.titleContains("Capgemini"));
        System.out.println("Successfully loaded page. New Title: " + driver.getTitle());
    }

}
