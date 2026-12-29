package com.practicetestautomation.tests.exceptions;
import com.practicetestautomation.pageobjects.ExceptionsPage;
import com.practicetestautomation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;

public class ExceptionsTests extends BaseTest
{
    @Test
    public void noSuchElementExceptionTest()
    {
        ExceptionsPage ep=new ExceptionsPage(driver);
        ep.visit("https://practicetestautomation.com/practice-test-exceptions/");
        ep.pushAddButton();
        Assert.assertTrue(ep.isRowTwoDisplayed(),"Row 2 input field is not displayed");
    }

   @Test
    public void timeoutExceptionTest()
    {
        ExceptionsPage ep=new ExceptionsPage(driver);
        ep.visit("https://practicetestautomation.com/practice-test-exceptions/");
        ep.pushAddButton();
        Assert.assertTrue(ep.isRowTwoDisplayed(),"Row 2 input field is not displayed");
    }

    @Test
    public void elementNotInteractableExceptionTest()
    {
        ExceptionsPage ep=new ExceptionsPage(driver);
        ep.visit("https://practicetestautomation.com/practice-test-exceptions/");
        ep.pushAddButton();
        ep.isRowTwoDisplayed();
        ep.enterFoodInRow2("Sushi");
        ep.saveRow2();
        Assert.assertEquals(ep.getSuccessMessage(),"Row 2 was saved","Message is not expected");
    }

    @Test
    public void invalidElementStateExceptionTest()
    {
        ExceptionsPage ep=new ExceptionsPage(driver);
        ep.visit("https://practicetestautomation.com/practice-test-exceptions/");
        ep.pushEditButton();
        ep.enterFoodInRow1("Sushi");
        ep.saveRow1();
        Assert.assertEquals(ep.getSuccessMessage(),"Row 1 was saved","Message is not expected");
    }


    @Test
    public void StaleElementReferenceExceptionTest()
    {
        ExceptionsPage ep=new ExceptionsPage(driver);
        ep.visit("https://practicetestautomation.com/practice-test-exceptions/");
        ep.pushAddButton();
        ep.isInstructionIdHiddenAfterWait();
      Assert.assertTrue(ep.isInstructionIdHiddenAfterWait(),"Instructions text is still displayed");

    }

}