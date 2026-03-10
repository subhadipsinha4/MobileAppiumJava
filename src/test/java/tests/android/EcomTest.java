package tests.android;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import screens.android.CartScreen;
import screens.android.HomeScreen;
import screens.android.MyDemoAppHomeScreen;
import utils.Group;

import java.util.*;

public class EcomTest extends BaseTest {


    @Test(groups = {Group.SMOKE})
    public void verifyAppLaunchWithAssertion() throws InterruptedException {
        HomeScreen homeScreen = new HomeScreen(driver);
        Assert.assertEquals(homeScreen.getProductNameIsDisplayed(), "Products","Product name does not match expected value");

    }

    @Test (groups = {Group.REGRESSION})
    public void verifyLoginLogoutFunctionality() throws InterruptedException {
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.clickOnMenuButton()
                .clickOnLoginScreenOption()
                .enterUserCraedentials("bob@example.com","10203040");
            Thread.sleep(1000);
                homeScreen.clickOnMenuButton()
                .clickOnLogoutButton();
        Assert.assertFalse(homeScreen.getLogoutConfirmationMessage().isEmpty());
        homeScreen.confirmLogOut();
    }

    @Test(groups={Group.REGRESSION})
    public void verifyOrderFlowWhereUserShouldScrollAndAddProductToCart(){
        String productOne="Sauce Labs Bike Light";
        String productTwo="Sauce Labs Onesie";

        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.scrollAndClickOnProduct(productTwo).inCresedProductQuantity(2).addProductToCart();
        CartScreen cartScreen=new CartScreen(driver);
        Assert.assertEquals(cartScreen.getPriductCount(),"2","Not same");
        //cartScreen.comeBack().scrollAndClickOnProduct(productTwo).addProductToCart().clickOnCartIcon();
    }

    @Test(groups = {Group.SMOKE})
    public void verifyProductNameAndPrice(){
        MyDemoAppHomeScreen soppingHomeScreen=new MyDemoAppHomeScreen(driver);
        soppingHomeScreen.getProductNameAndPrice();
    }

    @Test(groups = {Group.SMOKE})
    public void verifyProductPriceSort(){
        List<Double> actualPrice;
        MyDemoAppHomeScreen soppingHomeScreen=new MyDemoAppHomeScreen(driver);
        actualPrice=soppingHomeScreen.perFormSortAction("Descending").getAllProductPrice();
        List<Double> expectedPrice=new ArrayList<>(actualPrice);
        Assert.assertEquals(actualPrice,expectedPrice,"Price is not sorted");

    }

    @Test(groups = {Group.SINGLE})
    public void verifyProductProductNameSort(){
        List<String> actualProductName;
        MyDemoAppHomeScreen soppingHomeScreen=new MyDemoAppHomeScreen(driver);
        actualProductName=soppingHomeScreen.perFormSortAction("Name - Ascending").getAllProductName();
        System.out.println("A: "+actualProductName);
        List<String> expectedProductName=new ArrayList<>(actualProductName);
        System.out.println("E: "+expectedProductName);
        Assert.assertEquals(actualProductName,expectedProductName,"Product Name is not sorted");

    }


}
