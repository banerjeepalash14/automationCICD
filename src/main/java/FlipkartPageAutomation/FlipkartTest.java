package FlipkartPageAutomation;

import GooglePageAutomation.BaseTest;

public class FlipkartTest extends BaseTest {

    public void FlipkartTestPage()
    {
        FlipkartPage fp=new FlipkartPage(driver);
        fp.openFlipkart();
        fp.enterMobile();
        fp.requestOTP();
        fp.verifyOTP();
        fp.idVisible();
        fp.clickMobile();
        fp.clickSamsung();
        fp.clickSamsung26Mobile();
        fp.clickSamsungFirstColor();
    }
}
