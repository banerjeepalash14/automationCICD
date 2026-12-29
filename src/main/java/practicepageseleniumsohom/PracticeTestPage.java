package practicepageseleniumsohom;

import org.testng.annotations.Test;

public class PracticeTestPage extends BaseTest {

    @Test
    public void practicePageTest()
    {
        PracticePage page = new PracticePage(driver);
        page.open();
        page.fillAndResetForm(
                "Sohom Banerjee",
                "Sohom@2014",
                "sohom.banerjee@gmail.com",
                "8334894412",
                "Selenium Practice");
        page.performButtonInteractions();
        page.performWebElement();
        page.selectFromDropdown();
        page.selectFromMultiDropdown();
        page.clickDropdownButton();
        page.selectTools();
        page.tableAutomation();
        page.alertActions();
        page.clickCloseModals();
        page.iFrameOperation();
        page.dragAndDrop();
    }
}