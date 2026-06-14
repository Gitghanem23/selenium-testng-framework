package tests;

import TestComponents.BaseTest;
import org.example.pageobjects.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends BaseTest {
String productName="ZARA COAT 3";

@Test(dataProvider ="getData")
    public void submitOrder(HashMap<String,String>input)throws IOException,InterruptedException
{
    ProductCatalogue productCatalogue= landingPage.loginApplication(input.get("email"),input.get("password"));
    List<WebElement> products=productCatalogue.getProductList();
    productCatalogue.AddProductToCart(input.get("product"));
    CartPage cartPage=productCatalogue.goToCartPage();
    Thread.sleep(3000);
    Boolean match =cartPage.verifyProductDisplay(input.get("product"));
    Assert.assertTrue(match);
    CheckoutPage checkoutPage=cartPage.goToCheckout();
    checkoutPage.selectCountry("india");
    ConfirmationPage confirmationPage=checkoutPage.submitOrder();
    String confirmMessage=confirmationPage.getConfirmationMessage();
    Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

}
    @DataProvider
    public Object[][] getData() throws IOException
    {
        List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"/src/test/java/data/PurchaseOrder.json");
        return new Object[][]  {{data.get(0)}, {data.get(1) } };
    }
}
