package com.practicetestautomation.pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ExceptionsPage extends BasePage {

    private By addButtonLocator =  By.xpath("//button[@id='add_btn']");
    private By row1InputField =    By.xpath("//div[@id='row1']//input");
    private By row2InputField =    By.xpath("//div[@id='row2']//input");
    private By row1SaveButton =    By.xpath("//div[@id='row1']//button[@id='save_btn']");
    private By row2SaveButton =    By.xpath("//div[@id='row2']//button[@id='save_btn']");
    private By successMessage=     By.id("confirmation");
    private By editButtonLocator=  By.xpath("//button[@id='edit_btn']");
    private By instructionLocator= By.xpath("//p[@id='instructions']");

    public ExceptionsPage(WebDriver driver)
    {
        super(driver); //calling the constructor of the webpage
    }

    public void visit(String url)
    {
        driver.get(url);
    }


    public void pushAddButton()
    {
      driver.findElement(addButtonLocator).click();
    }

    public boolean isRowTwoDisplayed()
    {
        return waitForIsDisplayed(row2InputField);
    }

    public void pushEditButton()
    {
        driver.findElement(editButtonLocator).click();
    }

    public void enterFoodInRow1(String name)
    {
        WebElement row1Input=driver.findElement(row1InputField);
        row1Input.clear();
        row1Input.sendKeys(name);
    }

    public void enterFoodInRow2(String name)
    {
        driver.findElement(row2InputField).sendKeys(name);
    }

    public void saveRow1()
    {
        driver.findElement(row1SaveButton).click();
    }

    public void saveRow2()
    {
        driver.findElement(row2SaveButton).click();
    }

    public String getSuccessMessage()
    {
        return waitForElement(successMessage).getText();
    }

    public boolean isInstructionIdHiddenAfterWait()
    {
        return waitForIsHidden(instructionLocator);
    }

}