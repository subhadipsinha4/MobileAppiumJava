package screens.android;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.CommonAction;

public class CartScreen {


    private AndroidDriver driver;
    private CommonAction commonAction;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add To Cart']")
    private WebElement addTocart;

    @AndroidFindBy(accessibility = "Login")
    private WebElement login;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='counter plus button']")
    private WebElement inCresedButton;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='counter amount']/android.widget.TextView")
    private WebElement countAmount;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='cart badge']")
    private WebElement cartIocn;

    public CartScreen(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        commonAction = new CommonAction(driver);
    }

    public HomeScreen comeBack() {
        commonAction.navigateBack();
        return new HomeScreen(driver);
    }

    public CartScreen addProductToCart(){
        addTocart.click();
        return this;
    }

    public CartScreen inCresedProductQuantity(int count){
        for (int num=1;num <count; num++){
            inCresedButton.click();
        }
        return this;
    }

    public String getPriductCount(){
        return countAmount.getText();
    }

    public CartScreen clickOnCartIcon(){
        cartIocn.click();
        return this;
    }

}
