package screens.android;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.CommonAction;


public class HomeScreen{

    private AndroidDriver driver;
    private CommonAction commonAction;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Products']")
    private WebElement productName;

    @AndroidFindBy(xpath = "//*[@text='API Demos']")
    private WebElement headerText;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='open menu']")
    private WebElement clickOnMenuButton;

    @AndroidFindBy(xpath = "//*[@text='Log In']")
    private WebElement loginScreenOption;

    @AndroidFindBy(xpath = "//*[@text='Log Out']")
    private WebElement logOutScreenOption;

    @AndroidFindBy(id = "android:id/message")
    private WebElement logOutConfirmationMessage;
    @AndroidFindBy(id = "android:id/button1")
    private WebElement logOutButton;

    @AndroidFindBy(id = "android:id/alertTitle")
    private WebElement successfullMessage;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='android:id/button1']")
    private WebElement okButton;


    public HomeScreen(AndroidDriver driver) {
        commonAction = new CommonAction(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public HomeScreen verifyTitleIsDisplayed() {
        if (headerText == null || !headerText.isDisplayed()) {
            throw new AssertionError("Header text is not displayed");
        }
        return this;
    }

    public String getProductNameIsDisplayed() {
        return productName.getText();
    }


    public HomeScreen selectProductByName(String productName) {
        driver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).click();
        return this;
    }

    public HomeScreen clickOnMenuButton(){
        clickOnMenuButton.click();
        return this;
    }

    public LoginScreen clickOnLoginScreenOption(){
        loginScreenOption.click();
        return new LoginScreen(driver);
    }


    public HomeScreen clickOnLogoutButton() {
        logOutScreenOption.click();
        return this;
    }

    public String getLogoutConfirmationMessage(){
        return logOutConfirmationMessage.getText();
    }

    public HomeScreen confirmLogOut() {
       logOutButton.click();
       okButton.click();
        return this;
    }

    public String getConfimationLogoutMessage(){
        return successfullMessage.getText();
    }

    public CartScreen scrollAndClickOnProduct(String text) {
        commonAction.scrollToText(text);
        commonAction.actionClick(text);
        return new CartScreen(driver);
    }

    public HomeScreen comeBack() {
        commonAction.navigateBack();
        return this;
    }
}
