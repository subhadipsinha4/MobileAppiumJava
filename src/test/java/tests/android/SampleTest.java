package tests.android;

import base.BaseTest;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import screens.android.AlertScreen;
import screens.android.HomeScreen;
import utils.Group;

public class SampleTest extends BaseTest {

    public void verifyAppLaunch() {
        System.out.println("Test started");
        System.out.println("App launched successfully");
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.verifyTitleIsDisplayed();
    }

    @Test(groups ={Group.SMOKE})
    public void verifyAlerts(){
        AlertScreen alertScreen=new AlertScreen(driver);
        alertScreen.goToTest().clickOnAlertWithMessage().clickListDialog();
        Assert.assertFalse(alertScreen.getAlertText().isEmpty());
        alertScreen.selectCommand();
        Assert.assertFalse(alertScreen.getSelectedCommandText().isEmpty());
    }
}