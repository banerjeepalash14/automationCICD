package CapgeminiPageTestAutomation;
import org.testng.annotations.Test;

public class CapgeminiTest extends BaseTest {

    @Test
    public void CapgeminiPageTest() {
        CapgeminiPage cp = new CapgeminiPage(driver);
        cp.openCapgemini();
        cp.clickAcceptButton();
        cp.clickCapgeminiLocation();
        cp.selectLocationFromSearch("Argentina");
    }
}