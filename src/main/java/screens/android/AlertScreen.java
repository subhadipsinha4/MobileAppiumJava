package screens.android;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.CommonAction;

public class AlertScreen {

    private AndroidDriver driver;
    private CommonAction commonAction;

    public AlertScreen(AndroidDriver driver) {
        this.driver=driver;
        commonAction=new CommonAction(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='App']")
    private WebElement appText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Alert Dialogs']")
    private WebElement alertDialogs;

    @AndroidFindBy(id = "two_buttons")
    private WebElement okCancelDlg;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='android:id/button1']")
    private WebElement okButton;

    @AndroidFindBy(id="select_button")
    private WebElement listDialogButton;

    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='android:id/alertTitle']")
    private WebElement alertTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Command three']")
    private WebElement commandThree;

    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='android:id/message']")
    private WebElement messageId;


    public AlertScreen goToTest(){
        appText.click();
        alertDialogs.click();
        return this;
    }
    public AlertScreen clickOnAlertWithMessage(){
        okCancelDlg.click();
        okButton.click();
        return this;
    }

    public AlertScreen clickListDialog(){
        listDialogButton.click();
        return this;
    }

    public String getAlertText(){
        return alertTitle.getText();
    }

    public AlertScreen selectCommand(){
        commandThree.click();
        return this;
    }
    public String getSelectedCommandText(){
        return messageId.getText();
    }


}
