package screens.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.CommonAction;

import java.util.*;

public class MyDemoAppHomeScreen {

    private AndroidDriver driver;
    private CommonAction commonAction;

    public MyDemoAppHomeScreen(AndroidDriver driver) {
        this.driver = driver;
        commonAction=new CommonAction(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='store item']//android.widget.TextView[@content-desc='store item text']")
    private List<WebElement> getProductsName1;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='store item']//android.widget.TextView[@content-desc='store item price']")
    private List<WebElement> productsPrices;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='sort button']")
    private WebElement sortButton;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='priceAsc']")
    private WebElement sortByPriceLowToHighOption;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='priceDesc']")
    private WebElement sortByPriceHighToLowOption;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='nameAsc']")
    private WebElement sortByProductNameAsc;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='nameDesc']")
    private WebElement sortByProductNameDesc;




    public List<String> getAllProductName(){
        Set<String> productName=new LinkedHashSet<>();
        int productCount=0;
        while(true){
         for(WebElement p: getProductsName1){
            productName.add(p.getText());
         }
         if(productCount==getProductsName1.size())
             break;
         productCount=getProductsName1.size();
         commonAction.scrollDown();
        }
     List<String> productNameList=new ArrayList<>(productName);
     for(String l: productNameList)
        System.out.println(l);
     return productNameList;
    }

    public List<Double> getAllProductPrice(){
        Set<Double> productPrice = new LinkedHashSet<>();
        int productCount = 0;
        while (true) {
            for (WebElement p : productsPrices) {
                String priceText = p.getText().replace("$", "");
                productPrice.add(Double.valueOf(priceText));
            }
            if (productCount == productPrice.size()) {
                break;
            }
            productCount = productPrice.size();
            commonAction.scrollDown();
        }
        List<Double> list = new ArrayList<>(productPrice);
        return list;
    }



    public MyDemoAppHomeScreen getProductNameAndPrice(){
        Map<String, String> products = new LinkedHashMap<>();
        int previousSize = 0;
        while (true) {
            for (int i = 0; i < getProductsName1.size(); i++) {
                String name = getProductsName1.get(i).getText();
                String price = productsPrices.get(i).getText().replace("$", "");
                products.put(name, price);
            }
            if (products.size() == previousSize) {
                break;
            }
            previousSize = products.size();
            commonAction.scrollDown();
        }
        for(String s: products.keySet()){
            System.out.println(s+" price "+products.get(s));
        }
        return this;
    }

    public void clickOnSortButton(String sortOption) {
        switch (sortOption){
            case "Ascending":
                sortByPriceLowToHighOption.click();
                break;
            case "Descending":
                sortByPriceHighToLowOption.click();
                break;
            case "Name - Descending":
                sortByProductNameDesc.click();
                break;
            case "Name - Ascending":
                sortByProductNameAsc.click();
                break;
            default:
                throw new IllegalArgumentException("Invalid sort option: " + sortOption);

        }
    }

    public MyDemoAppHomeScreen perFormSortAction(String sortOption) {
        sortButton.click();
        clickOnSortButton(sortOption);
        System.out.println("Selected sort option: " + sortOption);
        return this;
    }

}
