package practicepageseleniumsohom;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PracticePage extends BasePage {
    private static final String URL="https://www.sreenidhirajakrishnan.com/practice#section-1";

    private final By nameInput = By.id("text-input");
    private final By passwordInput = By.id("password-input");
    private final By emailInput = By.id("email-input");
    private final By phoneInput = By.id("phone-input");
    private final By textArea = By.id("textarea-input");
    private final By submitButton = By.id("form-submit");
    private final By resetButton = By.id("form-reset");

    private final By singleClickButton = By.id("single-click-btn");
    private final By doubleClickButton = By.id("double-click-btn");
    private final By rightClickButton = By.id("right-click-btn");
    private final By startDelayButton = By.id("start-delay-btn");
    private final By originalLabelButton = By.id("relabel-btn");
    private final By enableButton=By.id("delayed-enable-btn");

    private final By checkboxSelectAll= By.id("select-all");
    private final By checkboxSelectA= By.id("check-a");
    private final By checkboxSelectB= By.id("check-b");
    private final By checkboxSelectC= By.id("check-c");
    private final By selectRadioButtonOne=By.id("radio-1");
    private final By selectRadioButtonTwo=By.id("radio-2");
    private final By selectRevealCheckBox=By.id("reveal-checkbox");

    private final By selectDropdown=By.id("standard-select");
    private final By selectMultiDropdown=By.id("multi-select");
    private final By clickButtonDropdown=By.id("custom-dropdown-toggle");
    private final By clickButtonDropdownMenu= By.xpath("//ul[@data-testid='custom-dropdown-menu']/li");
    private final By stateArray=By.id("dynamic-select");

    private final By tableAutomation=By.id("table-search");
    private final By tableElementVisible=By.xpath("//tbody[@data-testid='table-body']");

    private final By showAlertBtn=By.id("alert-btn");
    private final By showConfirmBtn=By.id("confirm-btn");
    private final By showPromptBtn=By.id("prompt-btn");

    private final By openModelBtn=By.id("open-modal-btn");
    private final By closeModelBtn=By.id("modal-close-btn");

    private final By iFrameSelect=By.xpath("//iframe[@title='practice-iframe']");
    private final By iFrameSubmitBtn=By.id("iframe-btn");
    private final By iFrameText=By.id("iframe-input");

    private final By dragOp=By.id("drag-source");
    private final By dropOp=By.id("drop-zone");

    public PracticePage(WebDriver driver)
    {
        super(driver);
    }

    public PracticePage open() {
        driver.get(URL);
        return this;
    }

    public void fillAndResetForm(String name, String password, String email, String phone, String message) {

        enterText(nameInput, name);
        System.out.println("Name entered Successfully");
        enterText(passwordInput, password);
        System.out.println("Password entered Successfully");
        enterText(emailInput, email);
        System.out.println("Email entered Successfully");
        enterText(phoneInput, phone);
        System.out.println("Contact entered Successfully");
        enterText(textArea, message);
        System.out.println("Message entered Successfully");

        click(submitButton);
        System.out.println("Submit button clicked Successfully ");
        click(resetButton);
        System.out.println("Reset button clicked Successfully ");

    }

    public void performButtonInteractions() {
        click(singleClickButton);
        System.out.println("Single clicked");
        doubleClick(doubleClickButton);
        System.out.println("Double clicked");
        rightClick(rightClickButton);
        System.out.println("Right clicked");

        // Keep this pause only if the page interaction specifically requires it.
        actions.moveToElement(findClickable(startDelayButton))
                .pause(java.time.Duration.ofSeconds(10))
                .doubleClick()
                .perform();

        clickSubmitWhenEnabled(enableButton);
        click(originalLabelButton);
    }

    public void performWebElement()
    {
        selectWebElement(checkboxSelectAll, true);
        System.out.println("All Checkbox are selected");
        selectWebElement(checkboxSelectAll, false);
        System.out.println("All Checkbox are de-selected");

        selectWebElement(checkboxSelectA, true);
        System.out.println("Checkbox A is selected");
        selectWebElement(checkboxSelectB, true);
        System.out.println("Checkbox B is selected");
        selectWebElement(checkboxSelectC, true);
        System.out.println("Checkbox C is selected");

        selectWebElement(selectRadioButtonOne, true);
        System.out.println("Radio Button 1 is selected");
        selectWebElement(selectRadioButtonTwo, true);
        System.out.println("Radio Button 2 is selected");

        selectWebElement(selectRevealCheckBox, true);
        System.out.println("Reveal Checkbox is selected");
    }

    public void selectFromDropdown() {
        selectDropdown(selectDropdown,3);
        System.out.println("Dropdown operation successfully done");
    }

    public void selectFromMultiDropdown()
    {
        selectMultiDropdown(selectMultiDropdown);
        System.out.println("Multiple selection in dropdown operation successfully done");
    }

   public void clickDropdownButton()
   {
       selectDropdownButton(clickButtonDropdown,clickButtonDropdownMenu,3);
       System.out.println("Button dropdown operation successfully done");
   }

   public void selectTools()
   {
     selectDropdown(stateArray,2);
     System.out.println("State array operation successfully done");
   }

   public void tableAutomation()
   {
       enterText(tableAutomation,"Anita");
       findVisible(tableElementVisible);
       slowDown();
       System.out.println("The name has appeared as it should be");
   }

   public void alertActions()
   {
       click(showAlertBtn);
       Alert alert=driver.switchTo().alert();
       alert.accept();
       System.out.println("Show Alert operation is successfully executed");

       click(showConfirmBtn);
       alert.accept();
       slowDown();
       System.out.println("Show Alert-accept operation is successfully executed");

       click(showConfirmBtn);
       alert.dismiss();
       slowDown();
       System.out.println("Dismiss Alert operation is successfully executed");

       click(showPromptBtn);
       alert.sendKeys("2014");
       alert.accept();
       slowDown();
       System.out.println("Alert send prompt operation is successfully executed");
   }
   public void clickCloseModals()
   {
       click(openModelBtn);
       System.out.println("Open Modal Button is clicked");
       click(closeModelBtn);
       System.out.println("Close Modal Button is clicked");
   }
   public void iFrameOperation()
   {
     iFrameOperation(iFrameSelect,iFrameText,iFrameSubmitBtn);
   }

   public void dragAndDrop()
   {
       dragAndDrop(dragOp,dropOp);
   }


}