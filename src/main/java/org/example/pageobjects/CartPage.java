package org.example.pageobjects;

import org.example.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComponent {
    WebDriver driver;

    @FindBy(id="checkout")
    WebElement checkoutEle;

    @FindBy(css=".cart_item .inventory_item_name")
    private List<WebElement> productTitles;

    private List<WebElement> cartProducts;
    public CartPage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }
    public Boolean verifyProductDisplay(String productName) {

        Boolean match = productTitles.stream()
                .anyMatch(product -> product.getText().equalsIgnoreCase(productName));

        return match;
    }
    public CheckoutPage goToCheckout(){
        checkoutEle.click();
        System.out.println("Click on the Checkout Button");
        return new CheckoutPage(driver);
    }
}
