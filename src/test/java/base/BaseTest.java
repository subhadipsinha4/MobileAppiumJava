package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

     protected AndroidDriver driver;

     private static final String APK_PATH = "./apk/app2.apk";
//     private static final String APP_PACKAGE = "io.appium.android.apis";
//     private static final String APP_ACTIVITY = "io.appium.android.apis.ApiDemos";
    private static final String APP_PACKAGE = "com.saucelabs.mydemoapp.rn";
    private static final String APP_ACTIVITY = "com.saucelabs.mydemoapp.rn.MainActivity";

     private static final String PLATFORM = System.getProperty("platform", "Android");
     private static final String PLATFORM_VERSION = System.getProperty("platformVersion");
     private static final String DEVICE_NAME = System.getProperty("deviceName");
     private static final String APPIUM_URL = System.getProperty("appiumUrl", "http://127.0.0.1:4723");

    @BeforeMethod(alwaysRun = true)
    public void setup() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", PLATFORM);
        caps.setCapability("platformVersion", PLATFORM_VERSION);
        caps.setCapability("deviceName", DEVICE_NAME);
        caps.setCapability("automationName", "UiAutomator2");

        File appFile = new File(APK_PATH);
        if (!appFile.isAbsolute()) {
            appFile = new File(System.getProperty("user.dir"), APK_PATH);
        }
        if (!appFile.exists()) {
            throw new SkipException(
                "APK not found at " + appFile.getAbsolutePath() + ". Place your APK in the apk folder (e.g. apk/app1.apk), then start Appium and an emulator/device."
            );
        }
        caps.setCapability("app", appFile.getAbsolutePath());
        caps.setCapability("appPackage", APP_PACKAGE);
        caps.setCapability("appActivity", APP_ACTIVITY);

        try {
            driver = new AndroidDriver(new URL(APPIUM_URL), caps);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        } catch (SessionNotCreatedException e) {
            throw new SkipException(
                "Appium session could not be created. Ensure Appium is running and a device/emulator is connected. " + e.getMessage()
            );
        }
    }

    @AfterMethod
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}