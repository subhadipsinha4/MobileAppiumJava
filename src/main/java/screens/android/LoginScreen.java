package screens.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginScreen {
    private AndroidDriver driver;

    public LoginScreen(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='container header']")
    private WebElement loginScreenHeader;

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='Username input field']")
    private WebElement userIdField;

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='Password input field']")
    private WebElement passwordField;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='Login button']")
    private WebElement loginButton;

    public String getLoginScreenHeaderText(){
        return loginScreenHeader.getText();
    }

    public HomeScreen enterUserCraedentials(String userId, String password){
        userIdField.clear();
        userIdField.sendKeys(userId);
        passwordField.clear();
        passwordField.sendKeys(password);
        loginButton.click();
        return new HomeScreen(driver);
    }
}
