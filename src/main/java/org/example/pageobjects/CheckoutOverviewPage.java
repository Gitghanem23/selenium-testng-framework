package org.example.pageobjects;

import org.example.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutOverviewPage extends AbstractComponent {
    WebDriver driver;
    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = ".cart_item .inventory_item_name")
    private List<WebElement> productTitles;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public Boolean verifyProductDisplay(String productName) {
        return productTitles.stream()
                .anyMatch(product -> product.getText().equalsIgnoreCase(productName));
    }

    public ConfirmationPage clickFinish() {
        finishButton.click();
        return new ConfirmationPage(driver);
    }

}
