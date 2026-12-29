package practicepageseleniumsohom;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    private static final Duration STEP_DELAY = Duration.ofMillis(3000);
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait wait1;
    protected final Actions actions;

    protected BasePage(WebDriver driver)  //Web Driver
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(45));
        this.wait1= new WebDriverWait(driver,Duration.ofSeconds(3));
        driver.manage().window().maximize();
        this.actions = new Actions(driver);
    }

    public static void scrollToCenterAndWait(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
                element
        );

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> (Boolean) ((JavascriptExecutor) d).executeScript(
                        "const r = arguments[0].getBoundingClientRect();" +
                                "return r.top >= 0 && r.left >= 0 &&" +
                                "       r.bottom <= window.innerHeight &&" +
                                "       r.right <= window.innerWidth;",element));
    }

    protected void slowDown() //slow down or delay
    {
        actions.pause(STEP_DELAY).perform();
    }

    public void clickSubmitWhenEnabled(By locator)
    {
        WebElement button = wait1.until(
                ExpectedConditions.elementToBeClickable(locator));
        button.click();
    }

    protected void selectDropdown(By locator, int position) // dropdown from top
    {
        WebElement dropdown = driver.findElement(locator);
        Select select = new Select(dropdown);

        List<WebElement> options = select.getOptions();
        int total = options.size();

        if (position < 1 || position > total) {
            throw new IllegalArgumentException(
                    "Position must be between 1 and " + total + " but found " + position);
        }
        select.selectByIndex(position -1);
        slowDown();
    }

    protected void selectDropdownButton(By buttonLocator, By optionLocator, int position) // dropdown button from top
    {
        wait.until(ExpectedConditions.elementToBeClickable(buttonLocator)).click();

        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionLocator));
        int total = options.size();

        if (position < 1 || position > total) {
            throw new IllegalArgumentException(
                    "Position must be between 1 and " + total + " but found " + position);
        }
        WebElement option= options.get(position-1);
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
        slowDown();
    }

    protected void selectMultiDropdown(By locator) //select Multidropdown
    {
        WebElement multiselect=driver.findElement(locator);
        if(multiselect.isDisplayed())
        {
            System.out.println("Multi-Select dropdown is displayed");
            Select languages=new Select(multiselect);
            languages.selectByIndex(0);
            languages.selectByIndex(2);
            slowDown();
        }
    }

    protected void iFrameOperation(By locator,By inputLocator,By submitLocator)
    {
      WebElement iFrameSelect=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
      driver.switchTo().frame(iFrameSelect);
      enterText(inputLocator,"Sohom Banerjee");
      slowDown();
      click(submitLocator);
      slowDown();
      System.out.println("The name is Sohom Banerjee");
    }

    protected void dragAndDrop(By dragLocator, By dropLocator)
    {
        WebElement source= wait.until(ExpectedConditions.visibilityOfElementLocated(dragLocator));
        WebElement target= wait.until(ExpectedConditions.visibilityOfElementLocated(dropLocator));
        new Actions(driver)
                .clickAndHold(source)
                .moveToElement(target)
                .pause(Duration.ofMillis(300))
                .release()
                .perform();
        slowDown();
        System.out.println("Drag and Drop operation Successful");
    }

    protected WebElement findVisible(By locator) //element visible
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement findClickable(By locator) //elements clickable
    {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement click(By locator) //element to be clikced
    {
        findClickable(locator).click();
        return null;
    }

    protected void selectWebElement(By locator, boolean b) {
        WebElement element = findClickable(locator);
        scrollToCenterAndWait(driver,element);
        slowDown();

        if (element.isSelected()!=b)
        {
            element.click();
        }
        wait.until(ExpectedConditions.elementSelectionStateToBe(element, b));

        slowDown();
    }

    protected void enterText(By locator, String text) {
        WebElement element = findVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void doubleClick(By locator) {
        WebElement element = findClickable(locator);
        actions.doubleClick(element).perform();
    }

    protected void rightClick(By locator) {
        WebElement element = findClickable(locator);
        actions.contextClick(element).perform();
    }
}