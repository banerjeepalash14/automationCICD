package CapgeminiPageTestAutomation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class CapgeminiPage {
    WebDriver driver;
    WebDriverWait wait;

    private By LocateCountryBtnGlobal =
            By.xpath("//a[@role='button' and contains(@aria-label,'Country')]");

    private By consentButton = By.id("truste-consent-button");

    private By searchCountry = By.id("search-location-input");

    public CapgeminiPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds((30)));
    }

    public void openCapgemini() {
        driver.get("https://www.capgemini.com/#");
        driver.manage().window().maximize();
    }

    public void clickAcceptButton() {
        WebElement acceptbtn = wait.until(ExpectedConditions.elementToBeClickable(consentButton));
        acceptbtn.click();
        System.out.println("The consent button accept is clicked");
    }

    public void clickCapgeminiLocation() {
        WebElement lc = wait.until(ExpectedConditions.elementToBeClickable(LocateCountryBtnGlobal));
        lc.click();
        System.out.println("The globe button is clicked");
    }

    public  void selectLocationFromSearch(String country) {
        // Step 1: Locate the search input and type the location text
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchCountry));
        searchInput.sendKeys(country);

        // Step 2: XPath for the li.lang-title block that becomes visible
        // (style switches from "display: none;" to "display: block;")
        String visibleRegionXpath =
                "//ul[@id='menu-location-menu-large']"
                        + "/li[contains(@class,'lang-title') and contains(@style,'display: block')]";

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(visibleRegionXpath)));

        // Step 3: XPath for the sub-menu <ul> nested inside that visible region
        String subMenuXpath = visibleRegionXpath + "/ul[contains(@class,'sub-menu')]";

        // Step 4: XPath for the first visible <li> inside the sub-menu
        // (skip any <li style="display: none;">), then grab its <a>
        String firstVisibleLinkXpath =
                subMenuXpath
                        + "/li[not(contains(@style,'display: none'))][1]//a";

        WebElement firstVisibleLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(firstVisibleLinkXpath)));

        // Step 5: Click the first visible matched link
        firstVisibleLink.click();
    }
}