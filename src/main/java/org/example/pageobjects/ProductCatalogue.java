package org.example.pageobjects;

import org.example.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalogue extends AbstractComponent {
    WebDriver driver;

    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(css=".inventory_item")
    List<WebElement> products;

    By spinner = By.cssSelector(".ngx-spinner-overlay");

    By productsBy =By.cssSelector(".inventory_item");
    By addToCart= By.cssSelector(".btn_inventory");


    public List<WebElement> getProductList(){
        waitForElementToAppear(productsBy);
        return products;
    }
    public WebElement getProductByName(String productName) {
        return products.stream()
                .filter(p -> p.findElement(By.cssSelector(".inventory_item_name"))
                        .getText().toLowerCase()
                        .contains(productName.toLowerCase()))
                .findFirst()
                .orElse(null);
    }
    public void AddProductToCart(String productName) throws InterruptedException{
        WebElement prod=getProductByName(productName);
        prod.findElement(addToCart).click();
        System.out.println("Add the Product to the cart");
    }



}
