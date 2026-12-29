package GooglePageAutomation;

import org.testng.annotations.Test;

public class GoogleTest extends BaseTest{

    @Test
    public void GoogleSearchTest()
    {
            GooglePage gp=new GooglePage(driver);
            gp.openGoogle();
            gp.enterSearchText("Capgemini");
            gp.waitForSuggestion();
            gp.clickFourthSuggestion();
            gp.waitForTitle("Capgemini");
    }

}
