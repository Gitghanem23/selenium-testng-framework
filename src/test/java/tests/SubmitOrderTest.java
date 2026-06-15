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
    // 1. Login using valid user
    ProductCatalogue productCatalogue= landingPage.loginApplication(input.get("email"),input.get("password"));
//2Verify that the Products page is displayed.
    List<WebElement> products=productCatalogue.getProductList();
    Assert.assertFalse(products.isEmpty());
//3 Add 2 products
    productCatalogue.AddProductToCart(input.get("product1"));
    productCatalogue.AddProductToCart(input.get("product2"));
    // 4. Open cart
    CartPage cartPage = productCatalogue.goToCartPage();

    // 5. Verify both products are displayed in cart
    Assert.assertTrue(cartPage.verifyProductDisplay(input.get("product1")));
    Assert.assertTrue(cartPage.verifyProductDisplay(input.get("product2")));

    // 6. Proceed to checkout
    CheckoutPage checkoutPage = cartPage.goToCheckout();

    // 7. Fill checkout information
    checkoutPage.fillCheckoutForm(
            input.get("firstName"),
            input.get("lastName"),
            input.get("postalCode")
    );
    // 8. Continue to checkout overview
    CheckoutOverviewPage checkoutOverviewPage = checkoutPage.submitCheckoutInfo();
    // 9. Verify overview contains correct products
    Assert.assertTrue(checkoutOverviewPage.verifyProductDisplay(input.get("product1")));
    Assert.assertTrue(checkoutOverviewPage.verifyProductDisplay(input.get("product2")));

    // 10. Complete the order
    ConfirmationPage confirmationPage = checkoutOverviewPage.clickFinish();

    // 11. Verify success confirmation message
    String confirmMessage = confirmationPage.getConfirmationMessage();

    Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thank you for your order!"));
}
    @DataProvider
    public Object[][] getData() throws IOException
    {
        List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"/src/test/java/data/PurchaseOrder.json");
        return new Object[][]  {{data.get(0)}, {data.get(1) },{data.get(2)}};
    }
}
